package controller.profile;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.User;
import service.UserService;

public class ProfileController {

    @FXML private TextField tfNom;
    @FXML private TextField tfPrenom;
    @FXML private TextField tfEmail;
    @FXML private Label lblRole;
    @FXML private CheckBox chkActif;

    @FXML private Button btnEdit;
    @FXML private Button btnSave;
    @FXML private Button btnCancel;

    private final UserService userService = new UserService();
    private User currentUser;

    public void init(User user) {
        this.currentUser = user;

        if (currentUser == null) {
            alert(Alert.AlertType.ERROR, "Utilisateur non initialisé.");
            return;
        }

        loadData();
        setEditMode(false);
    }

    private void loadData() {
        tfNom.setText(currentUser.getNom());
        tfPrenom.setText(currentUser.getPrenom());
        tfEmail.setText(currentUser.getEmail());
        lblRole.setText(currentUser.getRole().name());
        chkActif.setSelected(currentUser.isActif());
    }

    private void setEditMode(boolean enable) {
        tfNom.setDisable(!enable);
        tfPrenom.setDisable(!enable);
        tfEmail.setDisable(!enable);
        chkActif.setDisable(!enable);

        btnSave.setVisible(enable);
        btnCancel.setVisible(enable);
        btnEdit.setVisible(!enable);
    }

    @FXML
    private void onEdit() {
        setEditMode(true);
    }

    @FXML
    private void onCancel() {
        loadData();
        setEditMode(false);
    }

    @FXML
    private void onSave() {
        currentUser.setNom(tfNom.getText());
        currentUser.setPrenom(tfPrenom.getText());
        currentUser.setEmail(tfEmail.getText());
        currentUser.setActif(chkActif.isSelected());

        boolean ok = userService.updateProfile(currentUser);

        if (ok) {
            alert(Alert.AlertType.INFORMATION, "Profil mis à jour avec succès.");
            setEditMode(false);
        } else {
            alert(Alert.AlertType.ERROR, userService.getLastError());
        }
    }

    private void alert(Alert.AlertType type, String msg) {
        new Alert(type, msg, ButtonType.OK).showAndWait();
    }
}

