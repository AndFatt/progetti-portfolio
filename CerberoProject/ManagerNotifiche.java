package org.example;

import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.BufferedInputStream;
import java.util.Random;

//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//------------------------------------------                   METODI NOTIFICHE MANAGER                    ------------------------------------------//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//


public class ManagerNotifiche {

    public ManagerNotifiche(){
    }

    public void mostraInfoAlert(String titleName, String msg, String pathIcon){

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titleName);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        Stage alertStage = (Stage) alert.getDialogPane().getScene().getWindow();

        if (pathIcon != null) {
            alertStage.getIcons().add(new Image(getClass().getResourceAsStream(pathIcon)));
        }

        alert.showAndWait();
    }

    public static Alert mostraWarningAlert(String titleName, String headerText , String msg, boolean showAndWait){

        Alert alert = new Alert(Alert.AlertType.WARNING);

        alert.setTitle(titleName);
        alert.setHeaderText(headerText);

        alert.setContentText(msg);

        try {
            AudioInputStream audioStream =
                    AudioSystem.getAudioInputStream(
                            new BufferedInputStream(
                                    ManagerNotifiche.class.getResourceAsStream("/sounds/notificaSound.wav")
                            )
                    );

            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
        if( showAndWait == true){
            alert.showAndWait();
            return null;
        }else {
            Random rand = new Random();
            alert.setX(rand.nextInt(300));
            alert.setY(rand.nextInt(300));
            alert.show();
            return alert;
        }

    }

    public void mostraErrorAlert(String titleName, String headerText , String msg){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titleName);
        alert.setHeaderText(headerText);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public void mostraWarnigTemporizzato(int tempo, String titleName, String headerText , String msg){ // NON influente sul gioco principale
        new Thread(() -> {
            try {
                // Pausa di n secondi (background)
                Thread.sleep(tempo);

                // comando al thread principale per la grafica (solo il principale puo interferire con la UI
                Platform.runLater(() -> {
                    try {
                        AudioInputStream audioStream =
                                AudioSystem.getAudioInputStream(
                                        new BufferedInputStream(
                                                getClass().getResourceAsStream("/sounds/notificaSound.wav")
                                        )
                                );

                        Clip clip = AudioSystem.getClip();
                        clip.open(audioStream);
                        clip.start();

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    mostraWarningAlert(
                            titleName,
                            headerText,
                            msg,
                            true
                    );
                });

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
}
