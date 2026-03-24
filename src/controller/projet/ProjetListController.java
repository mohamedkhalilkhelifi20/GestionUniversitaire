package controller.projet;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import model.*;
import model.enums.RoleUser;
import model.enums.StatutProjet;
import model.enums.TypeProjet;
import service.ProjetService;
import service.MatiereService;

import java.time.format.DateTimeFormatter;
import java.util.List;

public class ProjetListController {

    @FXML private TableView<Projet> tableProjet;
    @FXML private TableColumn<Projet, String> colTitre;
    @FXML private TableColumn<Projet, String> colMatiere;
    @FXML private TableColumn<Projet, String> colEncadrant;
    @FXML private TableColumn<Projet, String> colType;
    @FXML private TableColumn<Projet, String> colStatut;
    @FXML private TableColumn<Projet, Integer> colProgression;
    @FXML private TableColumn<Projet, String> colDateFin;
    @FXML private TableColumn<Projet, Void> colDetails;

    @FXML private ComboBox<StatutProjet> filterStatut;
    @FXML private ComboBox<TypeProjet> filterType;
    @FXML private ComboBox<Matiere> filterMatiere;
    @FXML private HBox filterBox;

    private final ProjetService projetService = new ProjetService();
    private final MatiereService matiereService = new MatiereService();

    private User currentUser;
    private ObservableList<Projet> masterData;
    private FilteredList<Projet> filteredData;

    /*INIT */
    public void init(User user) {
        this.currentUser = user;

        setupColumns();
        loadProjets();
        setupFilters();
    }

    /*COLUMNS */
    private void setupColumns() {

        colTitre.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getTitre()));

        colMatiere.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(
                        c.getValue().getMatiere() != null ? c.getValue().getMatiere().getNom() : "—"));

        colEncadrant.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(
                        c.getValue().getEncadrant() != null ? c.getValue().getEncadrant().getNom() : "—"));

        colType.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(
                        c.getValue().getTypeProjet().name()));

        colStatut.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(
                        c.getValue().getStatutProjet().name()));

        colProgression.setCellValueFactory(c ->
                new javafx.beans.property.SimpleIntegerProperty(
                        c.getValue().getProgressionGlobale()).asObject());

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        colDateFin.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(
                        c.getValue().getDateFinPrevue() != null
                                ? c.getValue().getDateFinPrevue().format(fmt)
                                : "—"));

        setupDetailsColumn();
    }

    /* LOAD PROJECTS*/
    private void loadProjets() {

        if (currentUser == null) {
            System.err.println("ProjetListController : currentUser non initialisé");
            tableProjet.getItems().clear();
            return;
        }

        List<Projet> projets;

        if (currentUser.getRole() == RoleUser.ENSEIGNANT) {
            projets = projetService.getByEncadrant(currentUser.getId());
        } else if (currentUser.getRole() == RoleUser.ETUDIANT) {
            projets = projetService.getByStudent(currentUser);
        } else {
            projets = projetService.getAll();
        }

        System.out.println("[PROJET UI] projets chargés = " + projets.size());

        masterData = FXCollections.observableArrayList(projets);
        filteredData = new FilteredList<>(masterData, p -> true);
        tableProjet.setItems(filteredData);
    }

    /*FILTERS */
    private void setupFilters() {

        if (currentUser.getRole() == RoleUser.ETUDIANT) {
            filterBox.setVisible(false);
            filterBox.setManaged(false);
            return;
        }

        filterStatut.getItems().setAll(StatutProjet.values());
        filterType.getItems().setAll(TypeProjet.values());
        filterMatiere.getItems().setAll(
                matiereService.getRelevantMatieres(currentUser));

        filterStatut.setOnAction(e -> applyFilters());
        filterType.setOnAction(e -> applyFilters());
        filterMatiere.setOnAction(e -> applyFilters());
    }

    @FXML
    private void clearFilters() {
        filterStatut.setValue(null);
        filterType.setValue(null);
        filterMatiere.setValue(null);
        applyFilters();
    }

    private void applyFilters() {

        if (currentUser.getRole() == RoleUser.ETUDIANT) {
            filteredData.setPredicate(p -> true);
            return;
        }

        filteredData.setPredicate(projet -> {

            if (filterStatut.getValue() != null &&
                    projet.getStatutProjet() != filterStatut.getValue())
                return false;

            if (filterType.getValue() != null &&
                    projet.getTypeProjet() != filterType.getValue())
                return false;

            if (filterMatiere.getValue() != null &&
                    projet.getMatiere() != null &&
                    projet.getMatiere().getId() != filterMatiere.getValue().getId())
                return false;

            return true;
        });
    }

    /*DETAILS*/
    private void setupDetailsColumn() {
        colDetails.setCellFactory(col -> new TableCell<>() {
            private final Button btn = new Button("👁");

            {
                btn.setOnAction(e -> openDetails(getTableView().getItems().get(getIndex())));
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });
    }

    private void openDetails(Projet p) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("Projet");
        a.setHeaderText(p.getTitre());
        a.setContentText(
                "Encadrant: " + p.getEncadrant().getNom() +
                        "\nStatut: " + p.getStatutProjet() +
                        "\nDescription:\n" + p.getDescription()
        );
        a.showAndWait();
    }
}
