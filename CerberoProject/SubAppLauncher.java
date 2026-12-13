package org.example;

import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;


//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//------------------------------------------                   METODI SUB-APP LAUNCHER                     ------------------------------------------//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//


public class SubAppLauncher {
    private Stage primaryStage;

    public SubAppLauncher(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void openExplorer(Stage primaryStage){
        VBox vBox = new VBox();
        vBox.setSpacing(10);
        vBox.setAlignment(Pos.TOP_LEFT);
        vBox.setPadding(new Insets(20, 0, 0, 20));
        vBox.setStyle("-fx-background-color: grey;"); // <-- sfondo grigio

        Stage stage = new Stage();
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/images/explorerLogo.png")));
        stage.setResizable(false);

        ExplorerManager em = new ExplorerManager();
        vBox.getChildren().add(em.start(stage));

        Scene scene = new Scene(vBox, 400, 300);

        stage.initModality(Modality.APPLICATION_MODAL);
        stage.initOwner(primaryStage);

        stage.setScene(scene);
        stage.setTitle("File explorer");
        stage.show();
    }

    public void openCMD(Stage primaryStage){
        VBox vBox = new VBox();
        vBox.setSpacing(10);
        vBox.setAlignment(Pos.TOP_LEFT);
        vBox.setPadding(new Insets(20, 0, 0, 20));
        vBox.setStyle("-fx-background-color: black;"); // <-- sfondo nero


        Stage stage = new Stage();
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/images/cmdLogo.png")));
        stage.setResizable(false);


        CMDManager cmdM = new CMDManager(primaryStage, stage);
        vBox.getChildren().add(cmdM.start());


        Scene scene = new Scene(vBox, 600, 300);

        stage.initModality(Modality.APPLICATION_MODAL);
        stage.initOwner(primaryStage);

        stage.setScene(scene);
        stage.setTitle("Command prompt");
        stage.show();


    }

    public void openEmail(Stage primaryStage){
        VBox vBox = new VBox();
        vBox.setSpacing(10);
        vBox.setAlignment(Pos.TOP_LEFT);
        vBox.setPadding(new Insets(20, 0, 0, 20));
        vBox.setStyle("-fx-background-color: whitesmoke;"); // <-- sfondo bianco-grigiastro


        Stage stage = new Stage();
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/images/emailLogo.png")));
        stage.setResizable(false);

        //nuova img (imagine mittente utente sconosciuto)
        Image img = new Image(getClass().getResourceAsStream("/images/utenteSconosciutoImg.png"));
        ImageView iv = new ImageView(img);
        iv.setFitWidth(200);
        iv.setPreserveRatio(true);

        // Creazione di una linea orizzontale (come tag <HR> in HTML)
        Separator hr = new Separator();
        hr.setOrientation(Orientation.HORIZONTAL);

        Text testoEmail = new Text(EmailManager.getTestoEmail());
        testoEmail.setFill(Color.BLACK);
        testoEmail.setFont(Font.font("Courier New", FontWeight.BOLD, 13));


        stage.setOnCloseRequest(event -> {
            if (GameState.getChapter() == 4) {
                // Se siamo nel capitolo 4, chiusura della finestra email avvia il timer di 3 minuti
                // Non consumiamo l'evento: permettiamo alla finestra di chiudersi normalmente
                TimeManager.startCountdownTimer(3 * 60, primaryStage); // 3 minuti = 180 secondi
            }
        });


        vBox.getChildren().addAll(iv,hr,testoEmail);

        Scene scene = new Scene(vBox, 1000, 600);

        stage.initModality(Modality.APPLICATION_MODAL);
        stage.initOwner(primaryStage);

        stage.setScene(scene);
        stage.setTitle("Email");
        stage.show();

    }

}
