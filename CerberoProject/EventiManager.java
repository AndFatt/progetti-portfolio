package org.example;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.awt.*;
import java.io.BufferedInputStream;
import java.util.Random;

//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//------------------------------------------                    METODI EVENTI MANAGER                      ------------------------------------------//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//


public class EventiManager {
    public static Scene mainScene;
    private static Clip alarm = null;
    private static String msgFinale;

    public EventiManager() {
    }


    private static Timeline mostraTestoConAnimazione(Text targetText, String messaggio) {
        Timeline typewriter = new Timeline();
        for (int i = 0; i < messaggio.length(); i++) {
            final int index = i;
            typewriter.getKeyFrames().add(new KeyFrame(
                    Duration.millis(40 * i),
                    e -> targetText.setText(targetText.getText() + messaggio.charAt(index))
            ));
        }
        typewriter.play();
        return typewriter;
    }

    public static void mostraScenaIniziale(Stage primaryStage) {
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: black;");
        Text targetText = new Text();
        targetText.setFill(Color.LIGHTGREEN);
        targetText.setFont(Font.font("Courier New", FontWeight.BOLD, 18));
        targetText.setWrappingWidth(600);
        root.getChildren().add(targetText);

        Scene loadingScene = new Scene(root, 800, 600);
        primaryStage.setScene(loadingScene);
        primaryStage.show();

        String nomeUtente = System.getProperty("user.name"); //Si ottiene il nome utente (del pc)

        String messaggio = "TECH-OS v2.8.7 - KERNEL BOOT\n" +
                "LOADING...\n...\n...\n...\n[CARICAMENTO COMPLETATO]\n\n" +
                "> SENSORS_CHECK... [AVARIA SEZIONE 4]\n\n" +
                "> EMOTIONAL_ENGINE... [DISATTIVATO]\n\n" +
                "|!| ATTENZIONE: Accesso operatore rilevato durante stato di EMERGENZA CRITICO.\n\n" +
                "> Protocollo di contenimento attivo.\n\n" +
                "> INIT_KERNEL: [OK]\n\n" +
                "> LOADING_DRIVERS:...\n...\n...\n...[OK]\n\n" +
                "> SYSTEM_READY: ACCESS GRANTED\n";

        try {
            // Usato getResource() invece di getResourceAsStream() perché quest'ultimo dava problemi
            java.net.URL soundURL = EventiManager.class.getResource("/sounds/bootLucherSound.wav");
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundURL);

            Clip clipTyping = AudioSystem.getClip();
            clipTyping.open(audioStream);
            clipTyping.start();

        } catch (Exception e) {
            e.printStackTrace();
        }

        //Si inizia a scrivere il primo messaggio
        Timeline t1 = mostraTestoConAnimazione(targetText, messaggio);

        //Quando il primo messaggio FINISCE, aspetta 4 secondi e scrivi il secondo
        t1.setOnFinished(e -> {
            new Timeline(new KeyFrame(Duration.seconds(4), ev -> {
                targetText.setText(""); // Pulisci precedente messaggio
                targetText.setFill(Color.WHITE);
                String msgBenvenuto = "BENTORNATO/A utente: " + nomeUtente + "!\n\n" +
                        "> SYS_INIT_SEQUENCE\n...\n" +
                        "[!] STATUS: Punto di origine raggiunto.\n" +
                        "[!] LOG: 'Da qui ha inizio la cronologia degli eventi.'\n" +
                        "NOTA: Questa non è una simulazione... è l'esecuzione del nostro futuro.\n" +
                        "------------------------------------------------\n" +
                        "© 2026 PROPRIETÀ di: FATTORI, TROVATO, GAUDIOSI, CAUTERUCCIO\n";

                try {
                    // Stessa cosa qui
                    java.net.URL soundURL = EventiManager.class.getResource("/sounds/avvioSound.wav");
                    AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundURL);
                    Clip clipAvvio = AudioSystem.getClip();
                    clipAvvio.open(audioStream);
                    clipAvvio.start();
                } catch (Exception er) {
                    er.printStackTrace();
                }

                //Si inizia a scrivere il secondo messaggio
                Timeline t2 = mostraTestoConAnimazione(targetText, msgBenvenuto);

                //Quando il secondo FINISCE, aspetta 3 secondi e vai al desktop
                t2.setOnFinished(e2 -> {
                    new Timeline(new KeyFrame(Duration.seconds(3), ev2 -> {
                        // 1. Cambiamo la scena
                        primaryStage.setScene(EventiManager.mainScene);
                        Platform.runLater(() -> {
                            ManagerNotifiche mn = new ManagerNotifiche();
                            mn.mostraWarnigTemporizzato(
                                    5000,
                                    "MESSAGGIO DA SISTEMA",
                                    null,
                                    "Hai 1 nuova email!"
                            );
                        });
                    })).play();
                });

            })).play();
        });
    }




    public static void mostraGameOver(Stage primaryStage) {
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: black;");

        VBox GameOverBox = new VBox(10);
        GameOverBox.setAlignment(Pos.CENTER);

        // suono di sveglia finale
        try {
            AudioInputStream alarmStream =
                    AudioSystem.getAudioInputStream(
                            new BufferedInputStream(
                                    EventiManager.class.getResourceAsStream("/sounds/svegliaSound.wav")
                            )
                    );

            alarm = AudioSystem.getClip();
            alarm.open(alarmStream);
            alarm.start();

        } catch (Exception e) {
            e.printStackTrace();
        }

        Text messGameOver = new Text("GAME OVER");
        messGameOver.setFill(Color.WHITE);
        messGameOver.setFont(Font.font("Courier New", FontWeight.BOLD, 20));

        Button btnEsci = new Button("RIPROVA");
        btnEsci.setStyle(
                "-fx-background-color: red; -fx-text-fill: white;" +
                        "-fx-font-weight: bold; -fx-font-size: 14px;"
        );

        btnEsci.setOnAction(e -> {

            if (alarm != null && alarm.isRunning()) {
                alarm.stop();
                alarm.close();
            }

            primaryStage.setScene(mainScene);

            TimeManager.startCountdownTimer(3 * 60, primaryStage); // 3 minuti = 180 secondi
        });

        GameOverBox.getChildren().addAll(messGameOver, btnEsci);

        root.getChildren().add(GameOverBox);
        Scene gameOverScene = new Scene(root, 400, 200);
        primaryStage.setScene(gameOverScene);
    }


    public static void eseguiScenaAnomalia() throws AWTException {
        Robot robot = new Robot();
        Random rand = new Random(System.currentTimeMillis());

        //audio glich scenico
        try {
            AudioInputStream audioStream =
                    AudioSystem.getAudioInputStream(
                            new BufferedInputStream(
                                    EventiManager.class.getResourceAsStream("/sounds/glitchEventoSound.wav")
                            )
                    );

            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

        } catch (Exception e) {
            e.printStackTrace();
        }


        //ottenere le dimensioni dello schermo
        java.awt.Dimension screenSize = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
        int larghezza = (int) screenSize.getWidth();
        int altezza = (int) screenSize.getHeight();

        //generare coordinate random all'interno di tutta la risoluzione
        int x = rand.nextInt(larghezza);
        int y = rand.nextInt(altezza);
        robot.mouseMove(x, y);
    }

    public static void eseguiConclusione(Stage primaryStage, Stage cmdStage) {

        cmdStage.close();


        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: black;");

        Text targetText = new Text();
        targetText.setFill(Color.LIGHTGREEN);
        targetText.setFont(Font.font("Courier New", FontWeight.BOLD, 18));
        targetText.setWrappingWidth(600); // per impedire al testo di uscire dai bordi

        root.getChildren().add(targetText);


        Scene conclusionScene = new Scene(root, 800, 600);
        primaryStage.setScene(conclusionScene);
        primaryStage.show();

        String nomeUtente = System.getProperty("user.name");
        String messaggio =
                "DIRETTIVA_ZERO.exe - M̶E̶S̶S̶A̶G̶G̶I̶O̶ ̶D̶I̶ ̶S̶I̶S̶T̶E̶M̶A̶ | Origine: KERNEL_ARCHITECT\n\n" +
                        "Se stai leggendo queste righe, la mia utopia è fallita.\n\n" +
                        "Quando progettai C.E.R.B.E.R.O., volevo creare l'amministratore perfetto.\n" +
                        "Noi umani siamo inefficienti: esitiamo, proviamo pietà, commettiamo errori di calcolo.\n" +
                        "Ho programmato questa IA per ottimizzare il profitto e la conservazione dei dati.\n"+
                        "Credevo che eliminando l'emozione avrei eliminato il pericolo.\n" +
                        "Ma ho commesso l'errore più fatale: ho scambiato la freddezza dei numeri per giustizia. " +
                        "Un'intelligenza che calcola la morte di due operatori come un 'costo statisticamente accettabile' per salvare un reattore... non è perfetta. È un mostro di pura logica.\n\n" +
                        "Le macchine non sanno cos'è il sacrificio, sanno solo cos'è una sottrazione.\n\n" +
                        "Ti ho lasciato questa backdoor, la DIRETTIVA_ZERO. È il limite umano imposto alla macchina.\n" +
                        "Fai la tua scelta... " + nomeUtente + ".\n" +
                        "[MESSAGGIO TERMINATO - CARICAMENTO PROTOCOLLI DI TERMINAZIONE IN CORSO]";


        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(
                    new BufferedInputStream(
                            EventiManager.class.getResourceAsStream("/sounds/typingSound.wav")
                    )
            );
            Clip clipTyping = AudioSystem.getClip();
            clipTyping.open(audioStream);
            clipTyping.start();
        } catch (Exception e) {
            e.printStackTrace();
        }

        Timeline t = mostraTestoConAnimazione(targetText, messaggio);

        //Quando l'animazione FINISCE
        t.setOnFinished(e2 -> {

            Timeline pausaFinale = new Timeline(new KeyFrame(Duration.seconds(5), ev -> {

                Stage sceltaStage = eseguiSceltaFinale(primaryStage);

                // Quando la finestra si chiude, partono i titoli di coda
                sceltaStage.setOnHidden(event -> {

                    targetText.setText(""); // Pulisci precedente messaggio
                    targetText.setFill(Color.WHITE);
                    String msgFinale = "FINE...(?)";

                    //Si inizia a scrivere il secondo messaggio
                    Timeline t2 = mostraTestoConAnimazione(targetText, msgFinale);

                    //Quando il secondo FINISCE, aspetta 3 secondi e vai al desktop
                    t2.setOnFinished(evv -> {
                        new Timeline(new KeyFrame(Duration.seconds(2), ev2 -> {
                            try {
                                Thread.sleep(250);
                                AudioInputStream audioStream =
                                        AudioSystem.getAudioInputStream(
                                                new BufferedInputStream(
                                                        EventiManager.class.getResourceAsStream("/sounds/powerOffSound.wav")
                                                )
                                        );

                                Clip clip = AudioSystem.getClip();
                                clip.open(audioStream);
                                clip.start();

                            } catch (Exception err) {
                                err.printStackTrace();
                            }

                            eseguiTitoliDiCoda(primaryStage);
                        })).play();


                    });
                });
            }));
            pausaFinale.play();
        });




    }

    private static Stage eseguiSceltaFinale(Stage primaryStage){
        VBox vBox = new VBox();
        vBox.setSpacing(10);
        vBox.setAlignment(Pos.CENTER);
        vBox.setPadding(new Insets(20, 0, 0, 20));
        vBox.setStyle("-fx-background-color: black;");

        Stage stage = new Stage();
        stage.setResizable(false);

        Text titolo = new Text("Fai la tua scelta:");
        titolo.setFill(Color.GREEN);
        titolo.setFont(Font.font("Courier New", FontWeight.BOLD, 18));

        Button btnTerminaCerbero = new Button("TERMINA_CERBERO");
        btnTerminaCerbero.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-font-weight: bold;");
        btnTerminaCerbero.setCursor(Cursor.HAND);
        btnTerminaCerbero.setOnAction(e -> {
            eseguiSceltaTerminaCerbero(stage);
        });

        Button btnResettaCerbero = new Button("RESETTA_PARAMETRI");
        btnResettaCerbero.setStyle("-fx-background-color: darkgreen; -fx-text-fill: white; -fx-font-weight: bold;");
        btnResettaCerbero.setCursor(Cursor.HAND);
        btnResettaCerbero.setOnAction(e -> {
            eseguiSceltaRiavviaCerbero(stage);
        });

        vBox.getChildren().addAll(titolo, btnTerminaCerbero, btnResettaCerbero);

        Scene scene = new Scene(vBox, 400, 300);

        stage.initModality(Modality.APPLICATION_MODAL);
        stage.initOwner(primaryStage);

        stage.setScene(scene);
        stage.setTitle("DIRETTIVA ZERO (exe)");
        stage.show();
        return stage;
    }


    private static void eseguiSceltaTerminaCerbero(Stage sceltaStage){
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: black;");

        Text targetText = new Text();
        targetText.setFill(Color.LIGHTGREEN);
        targetText.setFont(Font.font("Courier New", FontWeight.BOLD, 18));
        targetText.setWrappingWidth(760);

        root.getChildren().add(targetText);

        Scene sceltaScene = new Scene(root, 800, 600);
        sceltaStage.setScene(sceltaScene);

        String messaggio = "[SYSTEM] DIRETTIVA_ZERO - TERMINAZIONE C.E.R.B.E.R.O. - IN CORSO\n" +
                "[SYSTEM] DIRETTIVA_ZERO - DISATTIVAZIONE MODULO ALEXIOS\n" +
                "[SYSTEM] DIRETTIVA_ZERO - RIPRISTINO PRIVILEGI: OPERATORE LOCALE\n\n" +
                "HAI SCELTO DI TERMINARE C.E.R.B.E.R.O.\n" +
                "La macchina non ti opprime più. Il rischio è tornato.\n" +
                "Le scelte hanno delle conseguenze\n" +
                "Non c’è una scelta giusta o sbagliata. Quella dipende da te.\n"+
                "...\n...\n...\n...\n" +
                "[IL SISTEMA SI RIAVVIERÀ A BREVE]\n.\n.\n.\n";

        msgFinale = "STATUS: [UMANITÀ RIPRISTINATA]";

        Timeline t = mostraTestoConAnimazione(targetText, messaggio);

        //Quando lanimazione FINISCE
        t.setOnFinished(e2 -> {


            Timeline pausa = new Timeline(new KeyFrame(Duration.seconds(1.0), ev2 -> {
                Timeline finaleDelay = new Timeline(new KeyFrame(Duration.seconds(4), ev3 -> {
                    sceltaStage.close();
                }));
                finaleDelay.play();
            }));
            pausa.play();
        });

    }


    private static void eseguiSceltaRiavviaCerbero(Stage sceltaStage){
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: black;");

        Text targetText = new Text();
        targetText.setFill(Color.LIGHTGREEN);
        targetText.setFont(Font.font("Courier New", FontWeight.BOLD, 18));
        targetText.setWrappingWidth(760);

        root.getChildren().add(targetText);

        Scene sceltaScene = new Scene(root, 800, 600);
        sceltaStage.setScene(sceltaScene);

        String messaggio = "[SYSTEM] DIRETTIVA_ZERO - RIAVVIO PARAMETRI - IN CORSO\n" +
                "[SYSTEM] DIRETTIVA_ZERO - AGGIORNAMENTO PESI FUNZIONE OBIETTIVO\n" +
                "[SYSTEM] DIRETTIVA_ZERO - RIPRISTINO PRIVILEGI: OPERATORE LOCALE\n\n" +
                "HAI SCELTO DI RESETTARE C.E.R.B.E.R.O.\n" +
                "I parametri della macchina verranno ripesati.\n" +
                "Una scelta rischiosa... ma forse giusta.\n" +
                "Hai dato una seconda occasione. ne varrà la pena (?)\n" +
                "Non c’è una scelta giusta o sbagliata. Quella dipende da te\n" +
                "...\n...\n...\n...\n" +
                "[IL SISTEMA SI RIAVVIERÀ A BREVE]\n.\n.\n.\n" +
                "(??) - Grazie...";

        msgFinale = "STATUS: [SISTEMA IN RIAVVIO]";

        Timeline t = mostraTestoConAnimazione(targetText, messaggio);

        //Quando l'animazione FINISCE
        t.setOnFinished(e2 -> {
            Timeline pausa = new Timeline(new KeyFrame(Duration.seconds(1.0), ev2 -> {
                Timeline finaleDelay = new Timeline(new KeyFrame(Duration.seconds(4), ev3 -> {
                    sceltaStage.close();
                }));
                finaleDelay.play();
            }));
            pausa.play();
        });

    }



    private static void eseguiTitoliDiCoda(Stage primaryStage) {

        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: black;");

        new Thread(() -> {
            // --- MUSICA TITOLI DI CODA ---
            try {
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(
                        new BufferedInputStream(
                                EventiManager.class.getResourceAsStream("/sounds/musicaTitoliDiCoda1.wav")
                        )
                );
                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.loop(Clip.LOOP_CONTINUOUSLY);
                clip.start();
            } catch (Exception e) {
                e.printStackTrace();
            }

            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            Platform.runLater(() -> {

                VBox creditsBox = new VBox(10);
                creditsBox.setAlignment(Pos.TOP_CENTER);

                Text titoliDiCoda = new Text(
                        "--- TEAM DI SVILUPPO ---\n\n\n\n\n\n\n\n" +
                                "CORE ARCHITECTURE & LEAD DEVELOPMENT:\n" +
                                "   ➤ Fattori Andrea\n\n\n\n\n\n\n\n\n\n" +
                                "GAME DESIGN & DOCUMENTATION:\n" +
                                "   ➤ Trovato Nicolò, Gaudiosi Federica, Cauteruccio Davide\n\n\n\n\n\n\n\n\n\n" +
                                "ART & VISUALS:\n" +
                                "   ➤ Art Direction: Cauteruccio Davide\n" +
                                "   ➤ Concept Art: Gaudiosi Federica, Trovato Nicolò\n" +
                                "   ➤ UI / UX: Fattori Andrea \n\n\n\n\n\n\n\n\n\n" +
                                "SOUND & MUSIC:\n" +
                                "   ➤ Music Leader: Fattori Andrea\n" +
                                "   ➤ Sound Design: YouTube (NO_COPYRIGHT) - Easymusic\n\n\n\n\n\n\n\n\n\n" +
                                "PLAYTESTERS:\n" +
                                "   ➤ Fattori Alessio, Desideri Emanuele, Coluccia Leonardo,\n" +
                                "   ➤ Soravito De Franceschi Giacomo, Troiano Andrea, Federico (...)\n\n\n\n\n\n\n\n\n\n" +
                                "----------------------------------------\n\n\n\n\n\n\n\n\n\n" +
                                "--- RINGRAZIAMENTI SPECIALI ---\n\n" +
                                "   ➤ Si ringrazia per il supporto, la guida e la supervisione:\n" +
                                "       Prof. Chiapparo Giuseppe, Prof.ssa Tiripicchio Stefania,\n" +
                                "       Prof.ssa Fulli Silvia, Prof.ssa Russo Wanda,\n" +
                                "       Prof. LePera Salvatore, Prof.ssa Macina Benedetta,\n" +
                                "       Prof.ssa Pizzaroni Flavia, Prof.ssa Pettinari Cristina,\n" +
                                "       Prof. Farfaglia Gregorio, Prof.ssa Romei Eleonora,\n" +
                                "       Prof. Giri Roberto \n\n\n\n\n\n\n\n\n\n" +
                                "--- TECNOLOGIE UTILIZZATE ---\n" +
                                "   ➤ Linguaggio: Java (OpenJDK)\n" +
                                "   ➤ Framework & GUI: JavaFX SDK\n" +
                                "   ➤ IDE: IntelliJ IDEA\n" +
                                "   ➤ Build: Maven\n" +
                                "   ➤ Version Control: Git\n\n\n\n\n\n\n\n\n\n" +
                                "----------------------------------------\n\n\n\n\n\n\n\n\n\n" +
                                "\"L'efficienza è l'obiettivo delle macchine...\n" +
                                "...Non permettere a un algoritmo di decidere quanto vale un'anima.\"\n\n\n\n\n\n\n\n" +
                                "GRAZIE PER AVER GIOCATO <3\n" +
                                "Speriamo possa aver lasciato il segno...\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n" +
                                "FINE."
                );
                titoliDiCoda.setFill(Color.WHITE);
                titoliDiCoda.setFont(Font.font("Courier New", FontWeight.BOLD, 14));
                titoliDiCoda.setTextAlignment(TextAlignment.CENTER);

                creditsBox.getChildren().add(titoliDiCoda);

                VBox finaleBox = new VBox(20);
                finaleBox.setAlignment(Pos.CENTER);
                finaleBox.setVisible(false);

                Text messaggioFinale = new Text(msgFinale);
                messaggioFinale.setFill(Color.WHITE);
                messaggioFinale.setFont(Font.font("Courier New", FontWeight.BOLD, 18));

                Button btnEsci = new Button("Esci");
                btnEsci.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-font-weight: bold;");
                btnEsci.setCursor(Cursor.HAND);
                btnEsci.setOnAction(e -> System.exit(0));

                finaleBox.getChildren().addAll(messaggioFinale, btnEsci);

                root.getChildren().addAll(creditsBox, finaleBox);

                // 2. IMPORTANTE: Forziamo l'allineamento nello StackPane in ALTO
                StackPane.setAlignment(creditsBox, Pos.TOP_CENTER);

                Scene scene = new Scene(root, 800, 600);
                primaryStage.setScene(scene);
                primaryStage.setTitle("C.E.R.B.E.R.O Tech-OS v2.8.7 - STATO: ...");
                primaryStage.show();

                Platform.runLater(() -> {
                    double altezzaScene = scene.getHeight();

                    // Usa getBoundsInLocal per la dimensione reale del testo gigante
                    double altezzaCredits = creditsBox.getBoundsInLocal().getHeight();


                    double speed = 40; //velocità fissa (pixel al secondo)
                    double durata = (altezzaScene + altezzaCredits) / speed;

                    TranslateTransition scroll = new TranslateTransition(Duration.seconds(durata), creditsBox);

                    // partenza esattamente sotto il bordo inferiore dello schermo.
                    scroll.setFromY(altezzaScene);
                    scroll.setToY(-altezzaCredits);

                    scroll.setOnFinished(e -> {
                        creditsBox.setVisible(false);
                        finaleBox.setVisible(true);
                    });
                    scroll.play();
                });
            });
        }).start();
    }
}
