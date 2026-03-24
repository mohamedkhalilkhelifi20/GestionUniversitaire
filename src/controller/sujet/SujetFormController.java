package controller.sujet;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import model.*;
import model.enums.*;
import service.MatiereService;
import service.SujetService;

import java.util.List;

public class SujetFormController {

    @FXML private Label lblTitle;
    @FXML private ComboBox<Matiere> cbMatiere;
    @FXML private TextField txtTitre;
    @FXML private TextArea txtDescription;
    @FXML private Button btnSave;

    private final SujetService sujetService = new SujetService();
    private final MatiereService matiereService = new MatiereService();

    private User currentUser;
    private Sujet currentSujet;

    @FXML
    public void initialize() {
        cbMatiere.setConverter(new StringConverter<Matiere>() {
            @Override public String toString(Matiere matiere) { return matiere != null ? matiere.getNom() : ""; }
            @Override public Matiere fromString(String string) { return null; }
        });
    }

    public void init(User user, Sujet sujet) {
        this.currentUser = user;
        this.currentSujet = sujet;
        setupMatiere();
        if (sujet == null) setupForCreate();
        else setupForEdit();
    }

    private void setupMatiere() {
        List<Matiere> matieres;
        if (currentUser.getRole() == RoleUser.ETUDIANT && currentUser instanceof Etudiant etu) {
            if (etu.getFiliere() != null && etu.getNiveau() != null)
                matieres = matiereService.getForEtudiant(etu.getFiliere().name(), etu.getNiveau().name());
            else {
                showAlert(Alert.AlertType.ERROR, "Profil étudiant incomplet.");
                matieres = List.of();
            }
        } else if (currentUser.getRole() == RoleUser.ENSEIGNANT)
            matieres = matiereService.getForEnseignantCreation(currentUser.getId());
        else matieres = List.of();

        cbMatiere.getItems().setAll(matieres);
        cbMatiere.setDisable(matieres.isEmpty());
        btnSave.setDisable(matieres.isEmpty());
        if (!matieres.isEmpty() && (currentSujet == null || currentSujet.getStatut() == StatutSujet.BROUILLON))
            btnSave.setDisable(false);
    }

    private void setupForCreate() {
        lblTitle.setText("Créer un sujet");
        btnSave.setText("Enregistrer");
        if (!cbMatiere.getItems().isEmpty()) cbMatiere.getSelectionModel().selectFirst();
    }

    private void setupForEdit() {
        lblTitle.setText("Modifier un sujet");
        btnSave.setText("Mettre à jour");
        cbMatiere.setValue(currentSujet.getMatiere());
        txtTitre.setText(currentSujet.getTitre());
        txtDescription.setText(currentSujet.getDescription());

        if (currentSujet.getStatut() != StatutSujet.BROUILLON) {
            disableEdition();
            showAlert(Alert.AlertType.INFORMATION,
                    "Modification non autorisée (Statut: " + currentSujet.getStatut() + ").");
        }
    }

    private void disableEdition() {
        txtTitre.setDisable(true);
        txtDescription.setDisable(true);
        cbMatiere.setDisable(true);
        btnSave.setDisable(true);
    }

    private boolean validate() {
        if (cbMatiere.getValue() == null) { showAlert(Alert.AlertType.WARNING, "Sélectionner une matière."); return false; }
        if (txtTitre.getText().isBlank()) { showAlert(Alert.AlertType.WARNING, "Titre obligatoire."); return false; }
        if (txtDescription.getText().isBlank()) { showAlert(Alert.AlertType.WARNING, "Description obligatoire."); return false; }
        return true;
    }

    private void showAlert(Alert.AlertType type, String msg) {
        new Alert(type, msg, ButtonType.OK).showAndWait();
    }

    @FXML
    public void onSave() {
        if (!validate()) return;
        if (currentSujet == null) insertSujet();
        else updateSujet();
        closeWindow();
    }

    private void insertSujet() {
        Matiere m = cbMatiere.getValue();
        OrigineSujet origine = calculerOrigineSujet(m, currentUser);
        Sujet s = new Sujet(0, m, txtTitre.getText(), txtDescription.getText(), origine, currentUser, StatutSujet.BROUILLON, null);

        if (sujetService.createSujet(s))
            showAlert(Alert.AlertType.INFORMATION, "Sujet créé avec succès (BROUILLON).");
        else showAlert(Alert.AlertType.ERROR, "Erreur création : " + sujetService.getLastError());
    }

    private void updateSujet() {
        if (currentSujet.getStatut() != StatutSujet.BROUILLON) {
            showAlert(Alert.AlertType.WARNING, "Modification impossible : sujet non BROUILLON.");
            return;
        }

        currentSujet.setTitre(txtTitre.getText());
        currentSujet.setDescription(txtDescription.getText());

        Matiere nouvelleMatiere = cbMatiere.getValue();
        if (nouvelleMatiere != null && !nouvelleMatiere.equals(currentSujet.getMatiere())) {
            currentSujet.setMatiere(nouvelleMatiere);
            currentSujet.setOrigine(calculerOrigineSujet(nouvelleMatiere, currentUser));
        }

        if (sujetService.updateByStudent(currentSujet))
            showAlert(Alert.AlertType.INFORMATION, "Sujet mis à jour avec succès.");
        else showAlert(Alert.AlertType.ERROR, "Erreur mise à jour : " + sujetService.getLastError());
    }

    @FXML public void onCancel() { closeWindow(); }
    private void closeWindow() { ((Stage) btnSave.getScene().getWindow()).close(); }

    private OrigineSujet calculerOrigineSujet(Matiere matiere, User createur) {
        if (createur.getRole() == RoleUser.ENSEIGNANT) return OrigineSujet.ENSEIGNANT;
        return switch (matiere.getModeProjet()) {
            case ETUD_ONLY, MIXED -> OrigineSujet.ETUDIANT;
            case PROF_ONLY -> OrigineSujet.ENSEIGNANT;
            default -> OrigineSujet.ETUDIANT;
        };
    }
}
