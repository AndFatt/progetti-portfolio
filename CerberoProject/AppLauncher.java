package org.example;

import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//------------------------------------------                     METODI APP LAUNCHER                       ------------------------------------------//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//


public class AppLauncher {
    public static Text timerText = new Text("TIMER: 03:00");;

    public VBox OpenApp(Stage primaryStage){

        //__TUTTI GLI ELEMENTI UNO SOTTO L'ALTRO__
        VBox vBox = new VBox();
        vBox.setSpacing(10);
        vBox.setAlignment(Pos.TOP_LEFT);

        //__SETTING LOGO APP__
        primaryStage.getIcons().add(new Image(getClass().getResourceAsStream("/images/LogoApp.ico")));

        //__CREAZIONE IMG APP__
        vBox.getChildren().add(newSubApp("/images/explorerLogo.png", primaryStage));
        vBox.getChildren().add(newSubApp("/images/cmdLogo.png", primaryStage));
        vBox.getChildren().add(newSubApp("/images/emailLogo.png", primaryStage));
        vBox.getChildren().add(newSubApp("/images/msgLogo.png", primaryStage));


        //__SETTING TIMER__ --> inizialmente nascosto ma presente nella home
        timerText.setFill(Color.RED);
        timerText.setFont(Font.font("Courier New", FontWeight.BOLD, 18));
        timerText.setVisible(false);
        vBox.getChildren().add(timerText);


        return vBox;
    }


    private ImageView newSubApp(String path, Stage primaryStage){

        //__SETTING IMMAGINE__
        Image img = new Image(getClass().getResourceAsStream(path));
        ImageView iv = new ImageView(img);
        iv.setFitWidth(100);
        iv.setPreserveRatio(true);

        //__CREAZIONE/GESTIONE OGGETTO MANAGER SUB-APP__
        SubAppManager sam = new SubAppManager(iv,path,primaryStage);
        sam.ascoltaClick();

        return iv;
    }

}
