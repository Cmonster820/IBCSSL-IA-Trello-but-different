import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.control.skin.*;
import javafx.application.*;

public class MainController {

    @FXML
    public void handleQuit() {
        Platform.exit();
    }
}
