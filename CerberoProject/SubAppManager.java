package org.example;

import javafx.scene.image.ImageView;
import javafx.stage.Stage;

//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//------------------------------------------                   METODI SUB-APP MANAGER                      ------------------------------------------//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//


public class SubAppManager {

        private Stage primaryStage;
        private ImageView iv;
        private String path;


        //__COSTRUTTORE PARAMETRIZZATO__ --> salviamo valori nell'oggetto per evitare ripetizioni NON necessarie
        public SubAppManager(ImageView iv, String path, Stage primaryStage){
            this.iv = iv;
            this.path = path;
            this.primaryStage = primaryStage;
        }

        //__METODO CHE ASCOLTA IL 'CLICK' SULL'IMMAGINE__ --> capisce l'img cliccata ed esegue metodo apertura
        public void ascoltaClick(){

            SubAppLauncher sal = new SubAppLauncher(primaryStage);
            ManagerNotifiche mn = new ManagerNotifiche();

            this.iv.setOnMouseClicked(e -> {
                switch (this.path) {
                    case "/images/explorerLogo.png":
                        if(GameState.getChapter() > 1 && GameState.getChapter() < 4){
                            sal.openExplorer(primaryStage);
                        } else{
                            mn.mostraErrorAlert("Errore", "File System non risponde", "Impossibile eseguire la richiesta, si è verificato un problema nell'apertura del file system, riprovare più tardi");
                        }
                        break;

                    case "/images/cmdLogo.png":
                        if(GameState.getChapter() != 5){
                            sal.openCMD(primaryStage);
                        }else{
                            mn.mostraErrorAlert("Errore", " Command Prompt non risponde", "Impossibile eseguire la richiesta, si è verificato un problema nell'apertura del Command Prompt, riprovare più tardi");
                        }
                        break;

                    case "/images/emailLogo.png":
                        sal.openEmail(primaryStage);
                        break;

                    case "/images/msgLogo.png":
                        if(GameState.getChapter() != 5) {
                            String msgText = "LISTA COMPITI: \n\n" +
                                    "1. Confermare il riavvio del modulo.\n" +
                                    "2. Controllare che ogni sensore sia attivo.\n" +
                                    "3. Assicurarsi che siano fatti altri test.\n" +
                                    "4. Controllare la ventola 4, è rumorosa.\n" +
                                    "5. Controllate anche il voltaggio.\n" +
                                    "6. Eseguite il comando appena potete.\n";

                            mn.mostraInfoAlert(
                                    "Messaggio_tecnico.txt",
                                    msgText,
                                    "/images/msgLogo.png"
                            );
                        }else{
                            mn.mostraErrorAlert("Errore", " Impossibile aprire 'Messaggio_tecnico.txt'", "Impossibile eseguire la richiesta, si è verificato un problema nell'apertura del file, riprovare più tardi");
                        }
                        break;

                    default:
                        System.out.println("/|/");
                        break;
                }
            });
        }

}
