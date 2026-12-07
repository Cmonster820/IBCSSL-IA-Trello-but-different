//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import javafx.animation.*;
import javafx.application.*;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.*;
import javafx.fxml.*;
import Backend.*;
import Frontend.*;
import java.time.Instant;
import java.util.*;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Logger logger = new Logger("/logs/latest.log");
        logger.log("Opening...");
        long opened = Instant.now().getEpochSecond();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/IA Demo Home Page.fxml"));
        try {
            Parent root = loader.load();
            logger.log("FXML Loaded, generating window");
            Scene scene = new Scene(root, 1280, 720);
            stage.setTitle("IA Thing");
            stage.setScene(scene);
            stage.show();
            logger.log("Window generated");
            logger.log("Loading Projects...");
            ArrayList<FProject> fprojects = loadProjects();
            WelcomeController wC = loader.getController();
            wC.makeStuffHappen(fprojects);
        } catch(Exception e) {
            logger.log("Encountered exception while loading FXML: " + e);
            endItAll(1);
        }
    }
    public ArrayList<FProject> loadProjects() {
        ArrayList<FProject> out = new ArrayList<>();
        out.add(new FProject("Test","This is the description it can be as long as necessary", 1796446800L,1796101200L));
        return out;
    }
    public static void endItAll(int status){
        System.exit(status);
    }
}