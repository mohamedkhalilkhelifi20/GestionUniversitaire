package controller.etudiant;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Tooltip;
import javafx.util.Duration;
import model.Etudiant;

public class MenuEtudiantController {

    @FXML
    private Button btnDashboard;
    @FXML
    private Button btnSujets;
    @FXML
    private Button btnProjets;
    @FXML
    private Button btnProfil;
    @FXML
    private Button btnLogout;

    private DashboardEtudiantController dashboard;
    private Etudiant etudiant;
    private int deltaY;

    @FXML
    protected void onActionIdSujets(ActionEvent event) {
        debug(event, "TODO: onActionIdSujets");
    }

    private void debug(Event event, String message) {
        //Stub. You must replace all stub calls with your own code.
        if (event.getSource() instanceof Node node) {
            deltaY += 42;
            Point2D pos = node.localToScreen(0, deltaY);
            message = message + "\nid:" + node.getId();
            Tooltip tooltip = new Tooltip(message);
            tooltip.show(node.getScene().getWindow(), pos.getX(), pos.getY());
            PauseTransition pause = new PauseTransition(Duration.seconds(1));
            pause.setOnFinished(e -> {
                tooltip.hide();
                deltaY -= 42;
            });
            pause.play();
        } else {
            message = message + "\n" + event.getSource();
            new Alert(Alert.AlertType.NONE, message, ButtonType.OK).show();
        }
        event.consume();
    }

    public void setDashboard(DashboardEtudiantController dashboard) {
        this.dashboard = dashboard;
    }

    public void init(Etudiant etu) {
        this.etudiant = etu;
    }

    @FXML
    private void initialize() {

        btnDashboard.setOnAction(e -> dashboard.showHome());
        btnSujets.setOnAction(e -> dashboard.showSujets());
        btnProjets.setOnAction(e -> dashboard.showProjets());
        btnProfil.setOnAction(e -> dashboard.showProfil());
        btnLogout.setOnAction(e -> dashboard.logout());
    }
}
