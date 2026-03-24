package controller.matiere;

import dao.MatiereDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.Enseignant;
import model.Matiere;
import model.enums.*;

public class MatiereFormController {

    @FXML private TextField inputNom;
    @FXML private ComboBox<ModeProjet> cbMode;
    @FXML private ComboBox<TypeProjet> cbType;
    @FXML private ComboBox<Evaluation> cbEval;
    @FXML private ComboBox<Niveau> cbNiveau;
    @FXML private ComboBox<Filiere> cbFiliere;
    @FXML private Button btnSave;
    @FXML private Button btnCancel;
    @FXML private Label errorLabel;

    private Matiere editing;
    private MatiereListController parent;
    private Enseignant enseignantConnecte;

    private final MatiereDAO dao = new MatiereDAO();

    @FXML
    public void initialize() {

        cbMode.getItems().setAll(ModeProjet.values());
        cbType.getItems().setAll(TypeProjet.values());
        cbEval.getItems().setAll(Evaluation.values());

        btnSave.setOnAction(e -> onSave());
        btnCancel.setOnAction(e -> close());
    }

    /* Injection de l’enseignant connecté + parent*/
    public void init(Enseignant ens, MatiereListController parent) {

        if (ens == null) {
            errorLabel.setText("Erreur interne : enseignant non reçu !");
            return;
        }

        this.enseignantConnecte = ens;
        this.parent = parent;

        // Limiter les ComboBox aux compétences de l'enseignant
        cbNiveau.getItems().setAll(ens.getNiveaux());
        cbFiliere.getItems().setAll(ens.getFilieres());
    }

    /* Mode Édition*/
    public void loadMatiere(Matiere m) {
        // Enregistre l'objet Matiere à modifier
        editing = m;

        if (m != null) {
            inputNom.setText(m.getNom());
            cbMode.setValue(m.getModeProjet());
            cbType.setValue(m.getTypeProjet());
            cbEval.setValue(m.getEvaluation());
            cbNiveau.setValue(m.getNiveau());
            cbFiliere.setValue(m.getFiliere());
        }
    }

    /* SAVE */
    private void onSave() {

        // Validation des champs
        if (inputNom.getText().isBlank()
                || cbMode.getValue() == null
                || cbType.getValue() == null
                || cbEval.getValue() == null
                || cbNiveau.getValue() == null
                || cbFiliere.getValue() == null) {

            errorLabel.setText("Veuillez remplir tous les champs.");
            return;
        }

        if (enseignantConnecte == null) {
            errorLabel.setText("Erreur interne : enseignant non injecté.");
            return;
        }

        boolean success;

        if (editing == null) {
            //MODE CREATION
            Matiere m = new Matiere(
                    0,
                    inputNom.getText(),
                    enseignantConnecte,
                    cbMode.getValue(),
                    cbType.getValue(),
                    cbEval.getValue(),
                    cbNiveau.getValue(),
                    cbFiliere.getValue()
            );

            success = dao.insert(m);

            if (success) {
                showInfo("Matière créée avec succès !");
            }
        }
        else {
            // MODE EDITION
            editing.setNom(inputNom.getText());
            editing.setModeProjet(cbMode.getValue());
            editing.setTypeProjet(cbType.getValue());
            editing.setEvaluation(cbEval.getValue());
            editing.setNiveau(cbNiveau.getValue());
            editing.setFiliere(cbFiliere.getValue());

            success = dao.update(editing);

            if (success) {
                showInfo("Matière mise à jour avec succès !");
            }
        }

        if (!success) {
            String errorMsg = dao.getLastError();
            System.err.println("Échec de l'opération (Insert/Update) : " + errorMsg);

            errorLabel.setText("Erreur BDD : " + errorMsg);
            return;
        }

        //  Rafraîchissement et fermeture
        parent.refreshList();
        close();
    }

    /* UI feedback*/
    private void showInfo(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setHeaderText(null);
        a.showAndWait();
    }

    private void close() {
        Stage stage = (Stage) btnSave.getScene().getWindow();
        stage.close();
    }
}
