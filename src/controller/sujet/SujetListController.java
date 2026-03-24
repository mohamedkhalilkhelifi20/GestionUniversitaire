package controller.sujet;

import controller.etudiant.InitializableForEtudiant;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import model.*;
import model.enums.*;
import service.SujetService;

import java.util.List;

public class SujetListController implements InitializableForEtudiant {

    @FXML private TableView<Sujet> tableSujet;
    @FXML private TableColumn<Sujet, String> colTitre;
    @FXML private TableColumn<Sujet, String> colMatiere;
    @FXML private TableColumn<Sujet, String> colOrigine;
    @FXML private TableColumn<Sujet, String> colStatut;

    @FXML private TableColumn<Sujet, Void> colEdit;
    @FXML private TableColumn<Sujet, Void> colDelete;
    @FXML private TableColumn<Sujet, Void> colAccept;
    @FXML private TableColumn<Sujet, Void> colRefuse;

    @FXML private Button btnAdd;
    @FXML private HBox filterBox;

    private final SujetService sujetService = new SujetService();
    private User currentUser;

    /* ================= INIT ================= */

    @Override
    public void init(Etudiant etudiant) {
        this.currentUser = etudiant;
        initCommon();
    }

    public void init(User user) {
        this.currentUser = user;
        initCommon();
    }

    private void initCommon() {
        setupColumns();
        setupButtons();
        loadSujets();
        setupVisibility();
    }

    /* ================= COLUMNS ================= */

    private void setupColumns() {

        colTitre.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(
                c.getValue().getTitre()));

        colMatiere.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(
                c.getValue().getMatiere().getNom()));

        colOrigine.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(
                c.getValue().getOrigine().name()));

        colStatut.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(
                c.getValue().getStatut().name()));

        setupEditColumn();
        setupDeleteColumn();
        setupAcceptColumn();
        setupRefuseColumn();
    }

    /*EDIT*/

    private void setupEditColumn() {
        colEdit.setCellFactory(col -> new TableCell<>() {

            private final Button btn = new Button("✏");

            {
                btn.setStyle("""
                    -fx-background-color: #f39c12;
                    -fx-text-fill: white;
                    -fx-font-weight: bold;
                """);

                btn.setOnAction(e -> {
                    Sujet s = getTableView().getItems().get(getIndex());
                    openForm(s);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                    return;
                }

                Sujet s = getTableView().getItems().get(getIndex());

                boolean canEdit =
                        currentUser.getRole() == RoleUser.ETUDIANT &&
                                s.getStatut() == StatutSujet.BROUILLON &&
                                s.getCreateur().getId() == currentUser.getId();

                setGraphic(canEdit ? btn : null);
            }
        });
    }

    /* DELETE*/

    private void setupDeleteColumn() {
        colDelete.setCellFactory(col -> new TableCell<>() {

            private final Button btn = new Button("🗑");

            {
                btn.setStyle("""
                    -fx-background-color: #e74c3c;
                    -fx-text-fill: white;
                    -fx-font-weight: bold;
                """);

                btn.setOnAction(e -> {
                    Sujet s = getTableView().getItems().get(getIndex());

                    Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                            "Supprimer ce sujet ?", ButtonType.YES, ButtonType.NO);

                    confirm.showAndWait().ifPresent(res -> {
                        if (res == ButtonType.YES) {
                            boolean ok = sujetService.deleteSujetEtudiant(
                                    s.getId(), currentUser.getId());

                            if (ok) loadSujets();
                            else showError(sujetService.getLastError());
                        }
                    });
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                    return;
                }

                Sujet s = getTableView().getItems().get(getIndex());

                boolean canDelete =
                        currentUser.getRole() == RoleUser.ETUDIANT &&
                                s.getStatut() == StatutSujet.BROUILLON &&
                                s.getCreateur().getId() == currentUser.getId();

                setGraphic(canDelete ? btn : null);
            }
        });
    }

    /* ACCEPT */

    private void setupAcceptColumn() {
        colAccept.setCellFactory(col -> new TableCell<>() {

            private final Button btn = new Button("✔");

            {
                btn.setStyle("-fx-background-color:#2ecc71; -fx-text-fill:white;");
                btn.setOnAction(e -> {
                    Sujet s = getTableView().getItems().get(getIndex());
                    boolean ok = sujetService.acceptSujet(s.getId(), currentUser.getId());
                    if (ok) loadSujets();
                    else showError(sujetService.getLastError());
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                    return;
                }

                Sujet s = getTableView().getItems().get(getIndex());

                boolean canAccept =
                        currentUser.getRole() == RoleUser.ENSEIGNANT &&
                                s.getStatut() == StatutSujet.BROUILLON &&
                                s.getMatiere().getEnseignant() != null &&
                                s.getMatiere().getEnseignant().getId() == currentUser.getId();

                setGraphic(canAccept ? btn : null);
            }
        });
    }

    /* REFUSE*/

    private void setupRefuseColumn() {
        colRefuse.setCellFactory(col -> new TableCell<>() {

            private final Button btn = new Button("✖");

            {
                btn.setStyle("-fx-background-color:#c0392b; -fx-text-fill:white;");
                btn.setOnAction(e -> {
                    Sujet s = getTableView().getItems().get(getIndex());
                    boolean ok = sujetService.refuseSujet(s.getId());
                    if (ok) loadSujets();
                    else showError(sujetService.getLastError());
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                    return;
                }

                Sujet s = getTableView().getItems().get(getIndex());

                boolean canRefuse =
                        currentUser.getRole() == RoleUser.ENSEIGNANT &&
                                s.getStatut() == StatutSujet.BROUILLON;

                setGraphic(canRefuse ? btn : null);
            }
        });
    }

    /* ACTIONS */

    private void setupButtons() {
        btnAdd.setOnAction(e -> openForm(null));
    }

    private void openForm(Sujet sujet) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/sujet/SujetForm.fxml"));
            Parent root = loader.load();

            SujetFormController controller = loader.getController();
            controller.init(currentUser, sujet);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.showAndWait();

            loadSujets();

        } catch (Exception e) {
            e.printStackTrace();
            showError("Erreur ouverture formulaire");
        }
    }

    private void loadSujets() {
        List<Sujet> list =
                currentUser.getRole() == RoleUser.ETUDIANT
                        ? sujetService.getAllForStudent(currentUser)
                        : sujetService.getAllForEnseignant(currentUser.getId());

        tableSujet.getItems().setAll(list);
    }

    private void setupVisibility() {
        boolean isEtudiant = currentUser.getRole() == RoleUser.ETUDIANT;
        colAccept.setVisible(!isEtudiant);
        colRefuse.setVisible(!isEtudiant);
    }

    private void showError(String msg) {
        new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK).showAndWait();
    }
}
