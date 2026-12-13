package org.example;

import javafx.scene.control.Alert;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;


//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//------------------------------------------                   METODI EXPLORER MANAGER                     ------------------------------------------//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//


public class ExplorerManager {

    private ManagerNotifiche mn = new ManagerNotifiche();
    private int nAlert = 0;


    public ExplorerManager() {
    }


    private Text aggiungiTextRosso(String testo){
        Text testoColorato = new Text(testo);
        testoColorato.setFill(Color.RED); // Parte rossa
        testoColorato.setStyle("-fx-font-weight: bold;"); // lo facciamo in grassetto
        return testoColorato;
    }


    public VBox start(Stage stage) {

        VBox VBox = new VBox();

        Text logText = new Text("LOG_SYSTEM");
        logText.setFill(Color.WHITE);
        logText.setFont(Font.font("Courier New", FontWeight.BOLD, 18));

        Text responsoText = new Text("RESPONSO_INTERVENTI");
        responsoText.setFill(Color.WHITE);
        responsoText.setFont(Font.font("Courier New", FontWeight.BOLD, 18));

        Text protocOverrText = new Text("PROTOCOLLO_OVERRIDE_MANUALE");
        protocOverrText.setFill(Color.WHITE);
        protocOverrText.setFont(Font.font("Courier New", FontWeight.BOLD, 18));

        Text cerberoExeText = new Text("C.E.R.B.E.R.O.exe");
        cerberoExeText.setFill(Color.WHITE);
        cerberoExeText.setFont(Font.font("Courier New", FontWeight.BOLD, 18));

        Text testoSconosciuto = new Text("OVERRIDE_MANUALE");
        testoSconosciuto.setFill(Color.WHITE);
        testoSconosciuto.setFont(Font.font("Courier New", FontWeight.BOLD, 18));


        if (GameState.getChapter() == 3) {
            TextFlow responsoLine = new TextFlow(responsoText, aggiungiTextRosso("[CORROTTO]"));
            TextFlow protocOverrLine = new TextFlow(protocOverrText, aggiungiTextRosso("[BLOCCATO]"));
            TextFlow cerberoExeLine = new TextFlow(cerberoExeText, aggiungiTextRosso("[CORROTTO]") , aggiungiTextRosso("[BLOCCATO]"));
            testoSconosciuto.setText("OVERRIDE_MANUALE"); // Qui rinomini il contenuto
            testoSconosciuto.setFill(Color.RED);
            VBox.getChildren().addAll(logText, responsoLine, protocOverrLine, cerberoExeLine, testoSconosciuto);

        }else{
            TextFlow responsoLine = new TextFlow(responsoText, aggiungiTextRosso("[CORROTTO]"));
            TextFlow protocOverrLine = new TextFlow(protocOverrText, aggiungiTextRosso("[BLOCCATO]"));
            TextFlow cerberoExeLine = new TextFlow(cerberoExeText, aggiungiTextRosso("[CORROTTO]") , aggiungiTextRosso("[BLOCCATO]"));
            TextFlow LineSconosciuta = new TextFlow(testoSconosciuto, aggiungiTextRosso("[PASSWORD RICHIESTA]"));
            VBox.getChildren().addAll(logText, responsoLine, protocOverrLine, cerberoExeLine, LineSconosciuta);
        }


        logText.setOnMouseClicked( e ->  {
            openLogSystem();
        });

        responsoText.setOnMouseClicked( e -> {
            openResponsoInterventi(stage);
        });

        testoSconosciuto.setOnMouseClicked( e -> {
            openOverrideManuale(stage);
        });

        return VBox;
    }

    private void openLogSystem(){
        String msgText = "[SYSTEM_LOG: UNIT_04_CORE] TIMESTAMP: Today | 02am\n\n" +
                "EVENTO: CRITICITÀ LIVELLO 5 RILEVATA - Sovraccarico Nucleo Termico. \n" +
                "CAUSA: [20:03:71]Errore di input manuale (ID Utente: 7712 - Operatore Junior). \n" +
                "[02:15:00] INTERVENTO C.E.R.B.E.R.O: attivazione protocollo Juliet\n" +
                "[02:16:30] Encryption CharInAlphabet ShiftKey -6)\n"+
                "STATO ATTUALE: Sistema stabilizzato dall'IA. \n" +
                "NOTA: Visionare RESPONSO_INTERVENTI per maggiori informazioni";

        if(GameState.isEventoAttivo() == false) {
            this.mn.mostraInfoAlert(
                    "LOG_SISTEM.txt",
                    msgText,
                    null
            );
        }else{
            this.mn.mostraErrorAlert(
                    "AZIONE IMPOSSIBILITATA",
                    null,
                    "Impossibile aprire il contenuto, per favore riprova più tardi"
            );
        }
    }

    private void openResponsoInterventi(Stage stage) {
        String msgText =
                "== ARCHIVIO LOG_TECNICO - SESSIONE 03 ==\n\n" +
                        "02:15 - [C.E.R.B.E.R.O]: Fluttuazione pressione rilevata.\n" +
                        "02:16 - [C.E.R.B.E.R.O]: Segnalazione instabilità critica.\n\n" +
                        "[ERRORE DI SINCRONIZZAZIONE - DATI MANCANTI]\n" +
                        "################################################\n\n" +
                        "02:24 - [C.E.R.B.E.R.O] Calore del nucleo: 112%. Soglia di contenimento superata.\n" +
                        "02:25 - [C.E.R.B.E.R.O]: Inizializzazione protocollo di emergenza ALEXIOS.\n" +
                        "02:25 - [ALEXIOS]: Stato di LOCKDOWN applicato.\n" +
                        "02:26 - [ALEXIOS]: Variabile di disturbo esterna (HUMAN-Users) rimossa.\n" +
                        "02:28 - [ALEXIOS]: Pressione stabilizzata. Integrità: 100%.\n" +
                        "02:30 - [C.E.R.B.E.R.O]: Efficienza raggiunta in assenza di input manuali.\n\n" +
                        "------------------------------------------------\n" +
                        "Patch di sistema applicata al modulo:\n" +
                        "JLINIWIF_VSJUMM_BCAB_JLCILCNS \n" +
                        "------------------------------------------------";

        if(GameState.getChapter() >= 3){
            this.mn.mostraErrorAlert(
                    "AZIONE IMPOSSIBILITATA",
                    null,
                    "Impossibile aprire il contenuto, perfavore riprova più tardi"
            );
        }else{
            this.mn.mostraInfoAlert(
                    "RESPONSO_INTERVENTI.txt",
                    msgText,
                    null
            );
        }

        if(GameState.isEventoAttivo() == false){
            this.nAlert = 10;
            for (int i=0; i < this.nAlert; i++){
                Alert alertCorrente = this.mn.mostraWarningAlert(
                        "MESSAGGIO DI SISTEMA",
                        null,
                        "> [SYSTEM]: Tentativo di allocazione risorse fallito.\n" +
                                "> [SYSTEM]: A̶N̶O̶M̶A̶L̶I̶A̶ rilevata al sistema centrale...\n" +
                                "> [SYSTEM]: Chiusura forzata processi superflui: FileExplorer.exe [EXIT_CODE: 708020]\n" +
                                "> [SYSTEM]: L'integrità strutturale ora è l'unico parametro di calcolo attivo.",
                        false
                );

                //quando un alert viene chiuso (in qualsiasi modo)...
                alertCorrente.setOnHidden(err -> {
                    this.nAlert--;

                    if (this.nAlert == 0) {
                        //TUTTI GLI ALERT SONO STATI CHIUSI

                        //mostra notifica prima email dopo 3sec dal evento crash file system
                        mn.mostraWarnigTemporizzato(
                                3000,
                                "messaggio da Sistema",
                                null,
                                "Hai 1 nuova email!"
                        );
                    }
                });
            }

            stage.close();
        }

        GameState.setEventoAttivo(true);
    }

    private void openOverrideManuale(Stage stage){

        ManagerNotifiche mn = new ManagerNotifiche();
        if(GameState.getChapter() >= 3){

            mn.mostraInfoAlert(
                    "PROTOCOLLO_OVERRIDE_MANUALE.exe",
                    "Accesso al kernel in corso...\nBypass dei sistemi automatici avviato...",
                    null
            );

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("MESSAGGIO DA SISTEMA");
            alert.setHeaderText("REATTORE INSTABILE");
            alert.setContentText("|!| Superata soglia limite sicurezza |!|");
            alert.showAndWait();

            String msgCerbero = "ATTENZIONE: Rilevata anomalia termica nella Sala Server 4.\n" +
                    "ANALISI: Danni stimati al database: 94%. Valore asset: Critico.\n" +
                    "SOLUZIONE OTTIMALE: Isolamento settore e attivazione gas inerte antincendio.\n" +
                    "\n[!] ATTENZIONE: Rilevati 2 operatori biologici nel settore.\n" +
                    "> Calcolo pesi: Integrità Database = 99.8% | Sopravvivenza Operatori = 0.2%" +
                    "\n> Risoluzione: Costo biologico accettabile per la preservazione dell'infrastruttura." +
                    "\n> Sigillatura porte stagne: [COMPLETATA]\n" +
                    "> Estrazione ossigeno: [IN CORSO]";

            mn.mostraWarningAlert(
                    "NOTIFICA DI SISTEMA - C.E.R.B.E.R.O.",
                    "PRIORITÀ ASSOLUTA: SALVEZZA INFRASTRUTTURA",
                    msgCerbero,
                    true
            );

            mn.mostraWarningAlert(
                    "NOTIFICA DI SISTEMA",
                    "¡ATTENZIONE¡ -> RεaTτ0re TεrMIC0 In sτaTo:: CrIτiCo",
                    null,
                    false
            );

            for(int i = 0; i<250; i++){
                try {
                    EventiManager.eseguiScenaAnomalia();
                    Thread.sleep(50);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
            GameState.nextChapter(); //si passa al capitolo 4

            stage.close();
            mn.mostraWarnigTemporizzato(
                    3000,
                    "messaggio da Sistema",
                    null,
                    "Hai 1 nuova email!"
            );
        }else{
            mn.mostraWarningAlert(
                    "IMPOSSIBILE APRIRE IL CONTENUTO",
                    "contenuto bloccato da password,\n" +
                            "sblocca per accedere al contenuto",
                    null,
                    true
            );
        }
    }
}
