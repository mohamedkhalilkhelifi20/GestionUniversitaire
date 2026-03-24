package controller.etudiant;

import controller.profile.ProfileController;
import controller.projet.ProjetListController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import model.Etudiant;
import utils.Navigator;

public class DashboardEtudiantController {

    @FXML private StackPane contentArea;
    @FXML private VBox menuContainer;

    private MenuEtudiantController menuController;
    private Etudiant etudiant;

    public void init(Etudiant etu) {
        this.etudiant = etu;
        loadMenu();
        showHome();
    }

    private void loadMenu() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/etudiant/menuEtudiant.fxml")
            );

            VBox menuView = loader.load();
            menuController = loader.getController();

            // Inject menu in left sidebar
            menuContainer.getChildren().setAll(menuView);

            // Connect menu: dashboard
            menuController.setDashboard(this);
            menuController.init(etudiant);


        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Erreur chargement menu étudiant");
        }
    }

    public void showHome() {
        load("/view/etudiant/homeEtudiant.fxml");
    }

    public void showSujets() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/sujet/SujetList.fxml")
            );

            Node view = loader.load();
            contentArea.getChildren().setAll(view);

            Object ctrl = loader.getController();
            if (ctrl instanceof InitializableForEtudiant initCtrl) {
                initCtrl.init(etudiant);
            }


        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Erreur chargement SujetList.fxml");
        }
    }

    public void showProjets() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/projet/ProjetList.fxml")
            );

            Node view = loader.load();
            contentArea.getChildren().setAll(view);

            ProjetListController controller = loader.getController();
            controller.init(etudiant);

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Erreur chargement ProjetList.fxml");
        }
    }

    public void showProfil() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/profile/profileView.fxml")
            );

            Node view = loader.load();
            contentArea.getChildren().setAll(view);

            ProfileController controller = loader.getController();
            controller.init(etudiant);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void logout() {
        Navigator.goToLogin();
    }

    private void load(String path) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(path));
            Node view = loader.load();

            contentArea.getChildren().setAll(view);

            if (loader.getController() instanceof InitializableForEtudiant ctrl) {
                ctrl.init(etudiant);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
