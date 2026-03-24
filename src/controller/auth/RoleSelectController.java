package controller.auth;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import model.enums.RoleUser;
import utils.Navigator;

public class RoleSelectController {
    @FXML
    private Button btnEtudiant;
    @FXML
    private Button btnEnseignant;
    @FXML
    private Button btnLogin;


    @FXML
    public void initialize() {

        btnEtudiant.setOnAction(e ->
                Navigator.goToRegister(RoleUser.ETUDIANT)
        );

        btnEnseignant.setOnAction(e ->
                Navigator.goToRegister(RoleUser.ENSEIGNANT)
        );

        btnLogin.setOnAction(e ->
                Navigator.goToLogin()
        );
    }
}

