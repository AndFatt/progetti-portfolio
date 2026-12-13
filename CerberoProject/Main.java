package org.example;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//------------------------------------------                    MAIN DELL'APPLICAZIONE                     ------------------------------------------//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//



public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        AppLauncher launcher = new AppLauncher();
        VBox vBox = new VBox();
        vBox.getChildren().add(launcher.OpenApp(primaryStage));
        vBox.setStyle("-fx-background-color: black;");

        // Prepariamo la scena principale ma NON la impostiamo ancora la scena
        Scene mainScene = new Scene(vBox, 800, 600);
        EventiManager.mainScene = mainScene;//lo salviamo per il cambi nel gioco

        primaryStage.setTitle("C.E.R.B.E.R.O Tech-OS v2.8.7");

        // FACCIAMO PARTIRE L'INTRO (che gestirà lei il cambio scena pricipale alla fine)
        EventiManager.mostraScenaIniziale(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
