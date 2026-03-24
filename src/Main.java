import dao.SingletonConnection;
import database.DBInitializer;
import javafx.application.Application;
import javafx.stage.Stage;
import utils.Navigator;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main extends Application {


    public static void main(String[] args) {
        SingletonConnection.getInstance();
        DBInitializer.initialize();
        launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        Navigator.setStage(stage);
        Navigator.goToRoleSelect();
    }
}
