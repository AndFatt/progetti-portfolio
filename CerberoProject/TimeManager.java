package org.example;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.BufferedInputStream;

//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//------------------------------------------                     METODI TIMER MANAGER                      ------------------------------------------//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//


public class TimeManager {

    private static Timeline countdownTimeline;
    private static int remainingSeconds = 0;
    private static Text timerText = AppLauncher.timerText;
    private static Clip countdownClip;

    public TimeManager(){
    }

    public static void stopCountdownTimer() {
        // ferma il timer ma NON lo nasconde
        if (countdownTimeline != null) {
            countdownTimeline.stop();
            countdownTimeline = null;
        }

        // ferma il tickettio
        if (countdownClip != null) {
            if (countdownClip.isRunning()) {
                countdownClip.stop();
            }
            countdownClip.close();
            countdownClip = null;
        }
    }


    public static void startCountdownTimer(int seconds, Stage primaryStage) {
        if (countdownTimeline != null && countdownTimeline.getStatus() == Animation.Status.RUNNING) {
            return;
        }

        remainingSeconds = seconds;
        timerText.setVisible(true);
        updateTimerText(remainingSeconds);

        // ferma/chiudi eventuale clip precedente (sicurezza)
        if (countdownClip != null && countdownClip.isRunning()) {
            countdownClip.stop();
            countdownClip.close();
            countdownClip = null;
        }

        try {
            AudioInputStream audioStream =
                    AudioSystem.getAudioInputStream(
                            new BufferedInputStream(
                                    TimeManager.class.getResourceAsStream("/sounds/timerSound.wav")
                            )
                    );

            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();

            countdownClip = clip;

        } catch (Exception e) {
            e.printStackTrace();
        }

        countdownTimeline = new Timeline(new KeyFrame(Duration.seconds(1), ev -> {
            remainingSeconds--;
            if (remainingSeconds <= 0) {
                // funzione che ferma la timer
                stopCountdownTimer();

                // mostra GAME OVER una sola volta
                Platform.runLater(() -> {
                    updateTimerText(0);
                    timerText.setVisible(false);
                    EventiManager.mostraGameOver(primaryStage);
                });

            } else {
                updateTimerText(remainingSeconds);
            }
        }));

        countdownTimeline.setCycleCount(Animation.INDEFINITE);
        countdownTimeline.playFromStart();
    }



    private static void updateTimerText(int totalSeconds) {
        int min = totalSeconds / 60;
        int sec = totalSeconds % 60;
        String s = String.format("%02d:%02d", min, sec);
        // Assicurati che l'update avvenga sul thread JavaFX (lo è perché Timeline gira su FX thread)
        timerText.setText("TIMER: " + s);
    }

}