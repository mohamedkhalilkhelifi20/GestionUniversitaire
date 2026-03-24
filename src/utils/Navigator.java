package utils;

import controller.auth.RegisterController;
import controller.enseignant.DashboardEnseignantController;
import controller.etudiant.DashboardEtudiantController;
import dao.EnseignantDAO;
import dao.EtudiantDAO;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.Enseignant;
import model.Etudiant;
import model.User;
import model.enums.RoleUser;

public class Navigator {

    private static Stage primaryStage;

    // SET STAGE
    public static void setStage(Stage stage) {
        primaryStage = stage;
    }

    // NAVIGATION SIMPLE
    public static void goToLogin() {
        load("/view/auth/login.fxml");
    }

    public static void goToRoleSelect() {
        load("/view/auth/role_select.fxml");
    }

    public static void goToRegister(RoleUser role) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    Navigator.class.getResource("/view/auth/register.fxml")
            );

            Parent root = loader.load();
            RegisterController controller = loader.getController();
            controller.setRole(role);

            setRoot(root);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DASHBOARD SELON RÔLE
    public static void goToDashboard(User user) {

        if (user == null) {
            throw new IllegalArgumentException("Utilisateur null !");
        }

        try {

            // ENSEIGNANT
            if (user.getRole() == RoleUser.ENSEIGNANT) {

                EnseignantDAO ensDao = new EnseignantDAO();
                Enseignant enseignant = ensDao.getId(user.getId());
                if (enseignant == null) {
                    throw new IllegalStateException("Enseignant introuvable en base !");
                }

                FXMLLoader loader = new FXMLLoader(
                        Navigator.class.getResource("/view/enseignant/dashboard_enseignant.fxml")
                );

                Parent root = loader.load();
                DashboardEnseignantController ctrl = loader.getController();
                ctrl.init(enseignant);

                setRoot(root);
                return;
            }

            // ===================== ÉTUDIANT =====================
            if (user.getRole() == RoleUser.ETUDIANT) {

                EtudiantDAO etuDao = new EtudiantDAO();
                Etudiant etu = etuDao.getById(user.getId());

                if (etu == null) {
                    throw new IllegalStateException("Étudiant introuvable en base !");
                }

                FXMLLoader loader = new FXMLLoader(
                        Navigator.class.getResource("/view/etudiant/dashboardEtudiant.fxml")
                );

                Parent root = loader.load();
                DashboardEtudiantController ctrl = loader.getController();
                ctrl.init(etu);

                setRoot(root);
                return;
            }

            // AUTRES RÔLES
            System.err.println("Rôle non supporté : " + user.getRole());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // MÉTHODES UTILITAIRES
    private static void load(String path) {
        try {
            FXMLLoader loader = new FXMLLoader(Navigator.class.getResource(path));
            Parent root = loader.load();
            setRoot(root);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void setRoot(Parent root) {
        if (primaryStage.getScene() == null) {
            primaryStage.setScene(new Scene(root));
        } else {
            primaryStage.getScene().setRoot(root);
        }
        primaryStage.show();
    }
}
