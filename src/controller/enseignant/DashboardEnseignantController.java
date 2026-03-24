package controller.enseignant;

import controller.matiere.MatiereListController;
import controller.profile.ProfileController;
import controller.projet.ProjetListController;
import controller.sujet.SujetListController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import model.Enseignant;
import utils.Navigator;

import java.io.IOException;
import java.net.URL;

public class DashboardEnseignantController {

    @FXML
    private StackPane contentArea;
    @FXML
    private MenuController menuContainerController;

    private Enseignant enseignant;

    public void init(Enseignant ens) {
        if (ens == null) {
            throw new IllegalArgumentException("L'objet Enseignant ne peut pas être null lors de l'initialisation.");
        }
        this.enseignant = ens;

        // LIAISON
        if (menuContainerController == null) {
            System.err.println("Alerte FXML: menuContainerController n'est pas injecté. Vérifiez l'fx:id='menuContainer' dans le FXML parent.");
        } else {
            menuContainerController.setDashboard(this);
        }


        showHome();
    }


    // navigation
    public void showHome() {
        loadView("/view/enseignant/home.fxml");
    }

    public void showMatiere() {
        final String fxmlPath = "/view/matiere/matiereList.fxml";

        try {
            URL fxmlLocation = getClass().getResource(fxmlPath);

            if (fxmlLocation == null) {
                throw new IllegalStateException("Le fichier FXML est introuvable: " + fxmlPath);
            }

            FXMLLoader loader = new FXMLLoader(fxmlLocation);

            Parent root = loader.load();

            // Dégager l'ancienne vue
            contentArea.getChildren().clear();
            // Ajouter la nouvelle vue
            contentArea.getChildren().add(root);

            // Initialiser le contrôleur de la liste des matières
            MatiereListController controller = loader.getController();

            if (controller == null) {
                throw new IllegalStateException("Le contrôleur MatiereListController n'a pas pu être récupéré.");
            }

            controller.init(this.enseignant);

        } catch (IllegalStateException e) {
            System.err.println("Erreur de chargement FXML : " + e.getMessage());
            e.printStackTrace();
        } catch (IOException e) {
            System.err.println("Erreur I/O lors du chargement FXML : " + fxmlPath);
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Erreur inattendue dans showMatiere() : " + e.getMessage());
            e.printStackTrace();
        }
    }


    public void showProjet() {
        final String fxmlPath = "/view/projet/ProjetList.fxml";

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();

            contentArea.getChildren().clear();
            contentArea.getChildren().add(root);

            ProjetListController controller = loader.getController();
            controller.init(this.enseignant);

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Erreur chargement ProjetList.fxml");
        }
    }

    public void showEquipe() {
        loadView("/view/enseignant/equipe_list.fxml");
    }

    public void showSoutenance() {
        loadView("/view/enseignant/soutenance_list.fxml");
    }


    public void logout() {
        Navigator.goToLogin();
    }

    public void showSujet() {
        final String fxmlPath = "/view/sujet/SujetList.fxml";

        try {
            URL fxmlLocation = getClass().getResource(fxmlPath);
            if (fxmlLocation == null) {
                throw new IllegalStateException("Le fichier FXML est introuvable: " + fxmlPath);
            }

            FXMLLoader loader = new FXMLLoader(fxmlLocation);
            Parent root = loader.load();

            //  Dégager l'ancienne vue
            contentArea.getChildren().clear();
            // Ajouter la nouvelle vue
            contentArea.getChildren().add(root);

            //Initialiser le contrôleur de la liste des sujets
            SujetListController controller = loader.getController();

            if (controller == null) {
                throw new IllegalStateException("Le contrôleur SujetListController n'a pas pu être récupéré.");
            }

            // Utiliser la nouvelle méthode init(User)
            controller.init(this.enseignant);

        } catch (Exception e) {
            System.err.println("Erreur inattendue dans showSujet() : " + e.getMessage());
            e.printStackTrace();
        }
    }
    public void showProfile() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/profile/profileView.fxml")
            );

            Parent root = loader.load();
            contentArea.getChildren().setAll(root);

            ProfileController controller = loader.getController();
            controller.init(this.enseignant);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadView(String path) {
        try {
            URL fxmlLocation = getClass().getResource(path);

            if (fxmlLocation == null) {
                throw new IllegalStateException("Le fichier FXML est introuvable: " + path);
            }

            FXMLLoader loader = new FXMLLoader(fxmlLocation);

            contentArea.getChildren().clear();
            contentArea.getChildren().add(loader.load());

        } catch (IllegalStateException | IOException e) {
            System.err.println("Erreur de chargement de vue : " + e.getMessage() + " (Chemin: " + path + ")");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Erreur inattendue dans loadView() : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
