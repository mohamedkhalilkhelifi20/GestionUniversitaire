package controller.enseignant;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MenuController {

    @FXML public Button btnHome;
    @FXML public Button btnMatiere;
    @FXML public Button btnProjet;
    @FXML public Button btnEquipe;
    @FXML public Button btnSoutenance;
    @FXML public Button btnLogout;
    @FXML public Button btnSujet;
    @FXML public Button btnProfile;

    private DashboardEnseignantController dashboard;

    public void setDashboard(DashboardEnseignantController d){
        this.dashboard =d;
        btnHome.setOnAction(e -> dashboard.showHome());
        btnMatiere.setOnAction(e -> dashboard.showMatiere());
        btnProjet.setOnAction(e -> dashboard.showProjet());
        btnSujet.setOnAction(e -> dashboard.showSujet());
        //btnEquipe.setOnAction(e -> dashboard.showEquipe());
        //btnSoutenance.setOnAction(e -> dashboard.showSoutenance());
        btnProfile.setOnAction(e -> dashboard.showProfile());
        btnLogout.setOnAction(e -> dashboard.logout());
    }
}
