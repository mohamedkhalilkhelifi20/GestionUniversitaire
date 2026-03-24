package controller.auth;

import dao.EnseignantDAO;
import dao.EtudiantDAO;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.FlowPane;
import model.Enseignant;
import model.Etudiant;
import model.enums.*;
import utils.Navigator;

import java.util.ArrayList;
import java.util.List;

public class RegisterController {

    @FXML private Label lblRole;
    @FXML private Label errorLabel;

    // Identité
    @FXML private TextField inputNom;
    @FXML private TextField inputPrenom;
    @FXML private TextField inputEmail;
    @FXML private PasswordField inputPassword;

    // Étudiant
    @FXML private TextField inputMatricule;
    @FXML private ComboBox<Niveau> cbNiveau;
    @FXML private ComboBox<Filiere> cbFiliere;

    // Enseignant simple propriétés
    @FXML private ComboBox<Grade> cbGrade;
    @FXML private ComboBox<SpecialiteEns> cbSpecialite;

    // Enseignant multi-assignations
    @FXML private Label lblNiv;
    @FXML private FlowPane boxNiveaux;

    @FXML private Label lblFil;
    @FXML private FlowPane boxFilieres;

    @FXML private Button btnRegister;
    @FXML private Button btnLogin;

    private RoleUser role;

    public void setRole(RoleUser r) {
        this.role = r;
        lblRole.setText("Créer un compte : " + r.name());
        adaptFormToRole();
    }

    @FXML
    public void initialize() {

        // Masquage intelligent
        inputMatricule.managedProperty().bind(inputMatricule.visibleProperty());
        cbNiveau.managedProperty().bind(cbNiveau.visibleProperty());
        cbFiliere.managedProperty().bind(cbFiliere.visibleProperty());

        cbGrade.managedProperty().bind(cbGrade.visibleProperty());
        cbSpecialite.managedProperty().bind(cbSpecialite.visibleProperty());

        lblNiv.managedProperty().bind(lblNiv.visibleProperty());
        boxNiveaux.managedProperty().bind(boxNiveaux.visibleProperty());
        lblFil.managedProperty().bind(lblFil.visibleProperty());
        boxFilieres.managedProperty().bind(boxFilieres.visibleProperty());

        // Remplissage simple
        cbNiveau.getItems().setAll(Niveau.values());
        cbFiliere.getItems().setAll(Filiere.values());
        cbGrade.getItems().setAll(Grade.values());
        cbSpecialite.getItems().setAll(SpecialiteEns.values());

        // Génération des checkboxes NIVEAUX
        for (Niveau n : Niveau.values()) {
            CheckBox cb = new CheckBox(n.name());
            cb.setUserData(n);
            cb.getStyleClass().add("checkbox-item");
            boxNiveaux.getChildren().add(cb);
        }

        // Génération des checkboxes FILIERES
        for (Filiere f : Filiere.values()) {
            CheckBox cb = new CheckBox(f.name());
            cb.setUserData(f);
            cb.getStyleClass().add("checkbox-item");
            boxFilieres.getChildren().add(cb);
        }

        btnLogin.setOnAction(e -> Navigator.goToLogin());
        btnRegister.setOnAction(e -> onRegister());
    }

    /* ADAPTATION DU FORMULAIRE SELON LE ROLE              */

    private void adaptFormToRole() {
        boolean isEtudiant = (role == RoleUser.ETUDIANT);
        boolean isEns = (role == RoleUser.ENSEIGNANT);

        // Étudiant
        inputMatricule.setVisible(isEtudiant);
        cbNiveau.setVisible(isEtudiant);
        cbFiliere.setVisible(isEtudiant);

        // Enseignant "classique"
        cbGrade.setVisible(isEns);
        cbSpecialite.setVisible(isEns);

        // Enseignant multi niveaux & filières
        lblNiv.setVisible(isEns);
        boxNiveaux.setVisible(isEns);
        lblFil.setVisible(isEns);
        boxFilieres.setVisible(isEns);
    }

    /* VALIDATION INSCRIPTION                              */

    private void onRegister() {

        errorLabel.setText("");

        String nom = inputNom.getText();
        String prenom = inputPrenom.getText();
        String email = inputEmail.getText();
        String pass = inputPassword.getText();

        if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            errorLabel.setText("Tous les champs sont obligatoires.");
            return;
        }

        if (role == RoleUser.ETUDIANT) {
            registerEtudiant(nom, prenom, email, pass);
        } else {
            registerEnseignant(nom, prenom, email, pass);
        }
    }

    /* ETUDIANT  */

    private void registerEtudiant(String nom, String prenom, String email, String pass) {

        if (cbNiveau.getValue() == null || cbFiliere.getValue() == null) {
            errorLabel.setText("Veuillez choisir un niveau et une filière.");
            return;
        }

        Etudiant e = new Etudiant(
                0, nom, prenom, email, "",
                RoleUser.ETUDIANT, true,
                inputMatricule.getText(),
                cbNiveau.getValue(),
                cbFiliere.getValue()
        );

        EtudiantDAO dao = new EtudiantDAO();
        if (!dao.insert(e, pass)) {
            errorLabel.setText(dao.getLastError());
            return;
        }

        Navigator.goToLogin();
    }

    /* ENSEIGNANT                                          */
    private void registerEnseignant(String nom, String prenom, String email, String pass) {

        if (cbGrade.getValue() == null || cbSpecialite.getValue() == null) {
            errorLabel.setText("Veuillez choisir grade et spécialité.");
            return;
        }

        List<Niveau> niveaux = new ArrayList<>();
        List<Filiere> filieres = new ArrayList<>();

        // Collecte niveaux
        for (Node node : boxNiveaux.getChildren()) {
            CheckBox cb = (CheckBox) node;
            if (cb.isSelected()) {
                niveaux.add((Niveau) cb.getUserData());
            }
        }

        // Collecte filières
        for (Node node : boxFilieres.getChildren()) {
            CheckBox cb = (CheckBox) node;
            if (cb.isSelected()) {
                filieres.add((Filiere) cb.getUserData());
            }
        }

        if (niveaux.isEmpty() || filieres.isEmpty()) {
            errorLabel.setText("Sélectionnez au moins un niveau et une filière enseignée.");
            return;
        }

        Enseignant ens = new Enseignant(
                0, nom, prenom, email, "",
                RoleUser.ENSEIGNANT, true,
                cbGrade.getValue(),
                cbSpecialite.getValue(),
                niveaux,
                filieres
        );

        EnseignantDAO dao = new EnseignantDAO();

        if (!dao.insert(ens, pass)) {
            errorLabel.setText(dao.getLastError());
            return;
        }

        Navigator.goToLogin();
    }
}
