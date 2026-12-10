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
        Label nl = new Label(p.name);
        nl.setStyle("-fx-font-size: 16px; -fx-text-fill: #000000; -fx-font-weight: bold;");
        Instant cI = Instant.ofEpochSecond(p.timeCreated);
        ZonedDateTime cDT = cI.atZone(ZoneId.systemDefault());
        DateTimeFormatter cF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z"); //none of this is from ai but I don't entirely understand it either
        String cD = cDT.format(cF);
        Instant lMI = Instant.ofEpochSecond(p.lastModified);
        ZonedDateTime lMDT = lMI.atZone(ZoneId.systemDefault());
        DateTimeFormatter lMF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z");
        String lMD = lMDT.format(lMF);
        Label cL = new Label("Created: "+cD);
        Label mL = new Label("Modified: "+lMD);
        cL.setStyle("-fx-font-size: 12px; -fx-text-fill: #000000;");
        mL.setStyle("-fx-font-size: 12px; -fx-text-fill: #000000;");
        VBox dB = new VBox(2,cL,mL);
        dB.setAlignment(Pos.CENTER_RIGHT);
        Region s = new Region();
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
