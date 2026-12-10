import Backend.*;
import Frontend.FProject;
import javafx.fxml.*;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.control.skin.*;
import javafx.application.*;
import javafx.scene.layout.*;
import javafx.util.Duration;

import java.util.*;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;


public class WelcomeController {
    @FXML
    private VBox ProjectContainer;

    public void makeStuffHappen(ArrayList<FProject> pList) { //I don't really know what to call this and by the time I do I won't be able to change it
        for (FProject p:pList){
            HBox card = createCard(p);
            ProjectContainer.getChildren().add(card);
        }
    }

    private HBox createCard(FProject p) {
        Label nl = new Label(p.name); //make name label (nl)
        nl.setStyle("-fx-font-size: 16px; -fx-text-fill: #000000; -fx-font-weight: bold;"); //set style of nl
        Instant cI = Instant.ofEpochSecond(p.timeCreated); //turn unix timestamp into Instant
        ZonedDateTime cDT = cI.atZone(ZoneId.systemDefault()); //I actually have no idea what this does other than get the timezone
        DateTimeFormatter cF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z");  //make a dateTimeFormatter
        String cD = cDT.format(cF); //turn cDT into a string with the above formatter
        Instant lMI = Instant.ofEpochSecond(p.lastModified); //turn lastModified into an instant
        ZonedDateTime lMDT = lMI.atZone(ZoneId.systemDefault()); //everything from here until otherwise stated is the same as for Created
        DateTimeFormatter lMF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z"); 
        String lMD = lMDT.format(lMF);
        Label cL = new Label("Created: "+cD); //ok I'm otherwise stating, this line creates a label for the created date
        Label mL = new Label("Modified: "+lMD); //this does the same as previous for last modified
        cL.setStyle("-fx-font-size: 12px; -fx-text-fill: #000000;"); //styling
        mL.setStyle("-fx-font-size: 12px; -fx-text-fill: #000000;"); //styling
        VBox dB = new VBox(2,cL,mL); //date Box (dB) creation
        dB.setAlignment(Pos.CENTER_RIGHT); //formatting
        Region s = new Region(); //spacer
        HBox.setHgrow(s,Priority.ALWAYS); 
        HBox card = new HBox(10,nl,s,dB);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(12,16,12,16));
        String dS = "-fx-background-color: #ffffff; -fx-border-color: #dcdcdc; -fx-border-radius: 6; -fx-background-radius: 6; -fx-cursor:hand;";
        String hS = "-fx-background-color: #e0e0e0; -fx-border-color: #cacaca; -fx-border-radius: 6; -fx-background-radius: 6; -fx-cursor:hand;";
        card.setStyle(dS);
        card.setOnMouseEntered(e->card.setStyle(hS));
        card.setOnMouseExited(e->card.setStyle(dS));
        Tooltip tt = new Tooltip(p.description);
        tt.setShowDelay(Duration.millis(250));
        tt.setWrapText(true);
        tt.setMaxWidth(300);
        Tooltip.install(card,tt);
        //card.setOnMouseClicked(e->openProject(p));
        return card;
    }
}
