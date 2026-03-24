package controller.auth;
import dao.auth.AuthService;
import javafx.fxml.FXML;


import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import model.User;
import utils.Navigator;

public class LoginController {

    @FXML
    private TextField inputEmail;
    @FXML
    private PasswordField inputPassword;
    @FXML
    private Label errorLabel;
    @FXML
    private Button btnLogin;
    @FXML
    private Button btnRegister;

    @FXML
    public void initialize() {
        btnRegister.setOnAction(e -> Navigator.goToRoleSelect());
        btnLogin.setOnAction(e -> onLogin());
    }

    private void onLogin() {
        String email = inputEmail.getText();
        String password = inputPassword.getText();

        AuthService auth = new AuthService();
        User user = auth.login(email, password);

        if (user == null) {
            errorLabel.setText("Email ou mot de passe incorrect.");
            return;
        }
        System.out.println("User connecté ID: " + user.getId());
        System.out.println("User connecté Rôle: " + user.getRole());
        System.out.println("User connecté Actif: " + user.isActif());
        System.out.println("User connecté Email: " + user.getEmail());
        Navigator.goToDashboard(user);
    }
}
