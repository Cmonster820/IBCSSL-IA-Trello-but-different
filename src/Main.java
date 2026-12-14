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
        launch(args); //this is some javaFX thing I don't know what it does under the hood
    }

    @Override
    public void start(Stage stage) {
        Logger logger = new Logger("/logs/latest.log"); //make a logger
        logger.log("Opening..."); //fancy system out println
        long opened = Instant.now().getEpochSecond(); //get the current time, I don't rememeber why this is here
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/IA Demo Home Page.fxml")); //make an FXMLLoader for the main thing (I didn't change the name because that would cause other issues I think)
        try {
            Parent root = loader.load(); //load FXML
            logger.log("FXML Loaded, generating window");
            Rectangle2D bounds = Screen.getPrimary().getVisualBounds();
            Scene scene = new Scene(root, bounds.getWidth(), bounds.getHeight()); 
            stage.setTitle("IA Thing"); //I don't actually know what the purpose of this is but the thing said to have it here
            stage.setScene(scene); //set the window to show the scene
            stage.show(); //show the window
            logger.log("Window generated");
            logger.log("Loading Projects...");
            ArrayList<FProject> fprojects = loadProjects(); //load projects into a list of frontend project (FProject) objects
            WelcomeController wC = loader.getController(); //get the instance of WelcomeController out of the loader
            wC.makeStuffHappen(fprojects); //make it happen in the room where it happens
        } catch(Exception e) { //error handling
            logger.log("Encountered exception while loading FXML: " + e);
            endItAll(1);
        }
    }
    public ArrayList<FProject> loadProjects() {
        ArrayList<FProject> out = new ArrayList<>();
        out.add(new FProject("Test","This is the description it can be as long as necessary", 1796446800L,1796101200L));
        return out;
    }
    public static void endItAll(int status){ //properly close stuff up
        System.exit(status);
    }
}