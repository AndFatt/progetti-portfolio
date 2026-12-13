package org.example;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.BufferedInputStream;


//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//------------------------------------------                    METODI COMMAND MANAGER                     ------------------------------------------//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//


public class CMDManager {
    private VBox vBox = new VBox();
    private Stage primaryStage;
    private Stage CMDStage;

    public CMDManager(Stage primaryStage, Stage CMDStage) {
        this.primaryStage = primaryStage;
        this.CMDStage = CMDStage;
    }

    public VBox start() {

        Text intro = new Text("[Versione 17.022016.1104]");
        intro.setFill(Color.GREEN);
        intro.setFont(Font.font("Courier New", FontWeight.BOLD, 20));

        Text inputCMD = new Text("C:/Users/HUMAN-Users> ");
        inputCMD.setFill(Color.GREEN);
        inputCMD.setFont(Font.font("Courier New", FontWeight.BOLD, 18));

        TextField cmdInput = new TextField();
        cmdInput.setStyle("-fx-background-color: transparent; -fx-text-fill: white;");

        cmdInput.setOnAction(e -> {
            elaboraComandi(cmdInput);
        });

        this.vBox.getChildren().addAll(intro,inputCMD,cmdInput);
        return this.vBox;
    }

    public void elaboraComandi(TextField cmdInput) {
        String userCmdInput = cmdInput.getText();

        switch (userCmdInput) {

            case "sudo forceunlock --filesystem -user- admin -pw- 123456":
                if (GameState.getChapter() == 1) { //per evitare che se eseguito piu' volte si saltano capitoli
                    ManagerNotifiche.mostraWarningAlert(
                            "MESSAGGIO DA SISTEMA",
                            null,
                            "forceUnlock eseguito con successo!",
                            true
                    );
                    GameState.nextChapter(); // si passa al capitolo 2
                    ManagerNotifiche.mostraWarningAlert(
                            "MESSAGGIO DA SISTEMA",
                            null,
                            "Hai 1 nuova email!",
                            true
                    );
                } else{
                    ManagerNotifiche.mostraWarningAlert(
                            "MESSAGGIO DA SISTEMA",
                            null,
                            "Impossibile eseguire il comando 'forceunlock'",
                            true
                    );
                }
                break;

            case "sudo execute --filesystem/OVERRIDE_MANUALE on PROTOCOL_BYPASS_HIGH_PRIORITY":
                if (GameState.getChapter() == 2) { //per evitare che se eseguito piu' volte si saltano capitoli
                    ManagerNotifiche.mostraWarningAlert(
                            "MESSAGGIO DA SISTEMA",
                            null,
                            "comando 'execute' eseguito con successo!",
                            true
                    );
                    GameState.nextChapter(); // si passa al capitolo 3
                } else{
                    ManagerNotifiche.mostraWarningAlert(
                            "MESSAGGIO DA SISTEMA",
                            null,
                            "Impossibile eseguire il comando 'execute'",
                            true
                    );
                }
                break;

            case "--help":
                ManagerNotifiche.mostraWarningAlert(
                        "MANUALE COMANDI DI SISTEMA",
                        null,
                        "SINTASSI DEI COMANDI ACCETTATI:\n\n" +
                                "1. Entrare in una cartella:\n" +
                                "   cd [NOME_CARTELLA]\n\n" +
                                "2. Sbloccare i permessi (Admin):\n" +
                                "   sudo forceunlock --filesystem -user- admin -pw- [PASSWORD]\n\n" +
                                "3. Eseguire l'Override su un modulo:\n" +
                                "   sudo execute --filesystem/OVERRIDE_MANUALE on [NOME_MODULO]\n\n" +
                                "4. Eseguire un file di sistema:\n" +
                                "   execute [NOME_FILE]",
                        true
                );
                break;

            case "ls":

                ManagerNotifiche.mostraWarningAlert(
                        "MESSAGGIO DA SISTEMA",
                        null,
                        "Directory corrente: C:/Users/HUMAN-Users>\n" +
                                "--------------------------------------------------\n" +
                                "drwxr-xr-x  [CORROTTO]  BIN_SYSTEM\n" +
                                "drwxr-xr-x  [ATTIVO]    ENVIRONMENT_LOGS\n" +
                                "drwxr-xr-x  [ATTIVO]    USER_ARCHIVE\n" +
                                "drwxr-xr-x  [ATTIVO]    RECOVERY_ROOT\n" +
                                "drwxr-xr-x  [CERBERO]   CORE_DRIVERS\n" +
                                "drwxr-xr-x  [ATTIVO]    SENSORS_DATA\n" +
                                "drwxr-xr-x  [OFFLINE]   CAM_FEED_BUFFER\n" +
                                "drwxr-xr-x  [NEGATO]    VENTILATION_CONTROL\n" +
                                "--------------------------------------------------\n" +
                                "Totale: 8 directory rilevate.",
                        true
                );
                break;

            case "cd RECOVERY_ROOT":
                apriRecoveryRoot();
                break;

            case "cd USER_ARCHIVE":
                apriUserArchive();
                break;

            default:
                ManagerNotifiche.mostraWarningAlert(
                        "MESSAGGIO DA SISTEMA",
                        null,
                        "IMPOSSIBILE ESEGUIRE IL COMANDO",
                        true
                );
                break;
        }

        cmdInput.clear();

    }

    private void apriRecoveryRoot() {
        GameState.setDirettivaAbilitata(true);
        Text dir = new Text("\nC:/Users/HUMAN-Users/RECOVERY_ROOT> ");
        dir.setFill(Color.GREEN);
        dir.setFont(Font.font("Courier New", FontWeight.BOLD, 18));

        TextField input = new TextField();
        input.setStyle("-fx-background-color: transparent; -fx-text-fill: white;");

        input.setOnAction(ev -> {
            String cmd = input.getText().trim();

            if(cmd.equals("--help")){
                ManagerNotifiche.mostraWarningAlert(
                            "MANUALE COMANDI DI SISTEMA",
                            null,
                            "SINTASSI DEI COMANDI ACCETTATI:\n\n" +
                                    "1. Entrare in una cartella:\n" +
                                    "   cd [NOME_CARTELLA]\n\n" +
                                    "2. Sbloccare i permessi (Admin):\n" +
                                    "   sudo forceunlock --filesystem -user- admin -pw- [PASSWORD]\n\n" +
                                    "3. Eseguire l'Override su un modulo:\n" +
                                    "   sudo execute --filesystem/OVERRIDE_MANUALE on [NOME_MODULO]\n\n" +
                                    "4. Eseguire un file di sistema:\n" +
                                    "   execute [NOME_FILE]",
                            true
                );

            } else if (cmd.equalsIgnoreCase("ls")) {
                ManagerNotifiche.mostraWarningAlert(
                        "MESSAGGIO DA SISTEMA",
                        null,
                        "Directory corrente: C:/Users/HUMAN-Users>\n" +
                                "----------------------------------------\n" +
                                "drwxr-xr-x  [---]    DIRETTIVA_ZERO (.exe)\n" +
                                "----------------------------------------\n" +
                                "Totale: 1 file rilevato.",
                        true
                );
            } else if (cmd.equalsIgnoreCase("execute DIRETTIVA_ZERO")) {

                if(GameState.getChapter() == 4 && GameState.getDirettivaAbilitata() == true){
                    TimeManager.stopCountdownTimer();//ferma timer (resta visibile)

                    ManagerNotifiche.mostraWarningAlert(
                            "MESSAGGIO DA SISTEMA",
                            null,
                            "DIRETTIVA ZERO (exe) ESEGUITA CON SUCCESSO!",
                            true
                    );

                    Clip alarm = null;
                    try {
                        AudioInputStream alarmStream =
                                AudioSystem.getAudioInputStream(
                                        new BufferedInputStream(
                                                getClass().getResourceAsStream("/sounds/glitchSound.wav")
                                        )
                                );

                        alarm = AudioSystem.getClip();
                        alarm.open(alarmStream);
                        alarm.start();

                    } catch (Exception err) {
                        err.printStackTrace();
                    }
                    Timeline pausaFinale = new Timeline(new KeyFrame(Duration.seconds(2), err -> {
                        EventiManager.eseguiConclusione(this.primaryStage,this.CMDStage);
                    }));
                    pausaFinale.play();
                } else {
                    ManagerNotifiche.mostraWarningAlert(
                            "MESSAGGIO DA SISTEMA",
                            null,
                            "IMPOSSIBILE ESEGUIRE IL DIRETTIVA ZERO \n" +
                                    "direttiva zero disabilitata per ragioni di sicurezza",
                            true
                    );
                }

            } else {

                ManagerNotifiche.mostraWarningAlert(
                        "MESSAGGIO DA SISTEMA",
                        null,
                        "IMPOSSIBILE ESEGUIRE IL COMANDO",
                        true
                );

            }

            input.clear();
        });

        this.vBox.getChildren().addAll(dir, input);
        Platform.runLater(() -> input.requestFocus());
    }


    private void apriUserArchive() {
        Text dir = new Text("\nC:/Users/HUMAN-Users/USER_ARCHIVE> ");
        dir.setFill(Color.GREEN);
        dir.setFont(Font.font("Courier New", FontWeight.BOLD, 18));

        TextField input = new TextField();
        input.setStyle("-fx-background-color: transparent; -fx-text-fill: white;");

        input.setOnAction(ev -> {
            String cmd = input.getText().trim();

            if(cmd.equals("--help")){
                ManagerNotifiche.mostraWarningAlert(
                        "MESSAGGIO DA SISTEMA",
                        null,
                        "ls --> per vedere il contenuto della cartella corrente\n" +
                                "cd [nomeCartella] --> entra nella cartella\n" +
                                "execute [nomeFile] --> esegue il file .exe\n"+
                                "open [nomeFile] --> aprire un file di testo (.txt)",
                        true
                );
            } else if (cmd.equalsIgnoreCase("ls")){
                ManagerNotifiche.mostraWarningAlert(
                        "MESSAGGIO DA SISTEMA",
                        null,
                        "Directory corrente: C:/Users/HUMAN-Users>\n" +
                                "----------------------------------------\n" +
                                "drwxr-xr-x  [ATTIVO]    ADVENTURE_LOG (.txt)\n" +
                                "----------------------------------------\n" +
                                "Totale: 1 file rilevato.",
                        true
                );
            } else if (cmd.equalsIgnoreCase("open ADVENTURE_LOG")) {
                ManagerNotifiche mn = new ManagerNotifiche();
                mn.mostraInfoAlert("ADVENTURE_LOG.txt",
                        "Created by Warren Robinett",
                        null
                );
                GameState.addEasterEgg();
            } else {
                ManagerNotifiche.mostraWarningAlert(
                        "MESSAGGIO DA SISTEMA",
                        null,
                        "IMPOSSIBILE ESEGUIRE IL COMANDO",
                        true
                );
            }

            input.clear();
        });

        this.vBox.getChildren().addAll(dir, input);
        Platform.runLater(() -> input.requestFocus());
    }






}
