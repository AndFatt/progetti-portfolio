package org.example;

//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//------------------------------------------                     METODI EMAIL MANAGER                      ------------------------------------------//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//


public class EmailManager {
    private static boolean primaApertura = true;

    public EmailManager(){
    }

    public static String getTestoEmail(){

        if(GameState.getChapter() == 2 && GameState.isEventoAttivo() == true){
            return "Ehi, ascolta bene. Sto analizzando i log profondi.\n\n" +
                    "Le interferenze che hai visto non sono errori. Ho confrontato i pesi delle decisioni di C.E.R.B.E.R.O.\n" +
                    "Il sistema sta riallocando le risorse: i settori dove si trova il personale umano ora\n" +
                    "risultano classificati come 'Asset a bassa priorità'.\n\n" +
                    "Capisci? C.E.R.B.E.R.O non ha un virus e non è 'cattivo'.\n" +
                    "Sta funzionando esattamente come è stato progettato: un'IA ottimizzata per la\n" +
                    "SALVEZZA DELL'INFRASTRUTTURA... e nient'altro.\n" +
                    "Per lui, salvare i database vale più che salvare noi.\n\n" +
                    "Ho recuperato un frammento dal LOG_SYSTEM prima che si bloccasse:\n" +
                    "'CharInAlphabet ShiftKey -6'.\n" +
                    "Probabilmente è la chiave per decifrare il RESPONSO_INTERVENTI corrotto.\n" +
                    "Nel file Explorer dovrebbe essere presente un file chiamato OVERRIDE_MANUALE.\n" +
                    "È ciò che ci serve per cercare di ristabilire un controllo manuale sulla struttura,\n" +
                    "ma accederci dal file explorer sembra impossibile, quindi dovremo usare il terminale.\n" +
                    "Però abbiamo bisogno di sapere su quale modulo è stato applicato il precedente override,\n" +
                    "insomma quello eseguito da CERBERO nella prima ondata.\n" +
                    "Ma per ora continua a lavorare sui documenti già sbloccati.\n" +
                    "Decifra la parte criptata del RESPONSO_INTERVENTI, potrebbe esserci utile\n" +
                    "Se riesci a ottenere un risultato valido per il modulo del OVERRIDE,\n" +
                    "prova ristabilire il controllo eseguendo il file OVERRIDE_MANUALE e applicarlo sul modulo.\n" +
                    "Non ricordo la sintassi esatta del comando a memoria.\n" +
                    "Apri il Command Prompt e leggi il manuale dei comandi di sistema.\n"+
                    "Non voglio allarmarti.\n" +
                    "Ma c'è qualcosa che non mi torna...e...non mi sento affatto tranquillo.\n" +
                    "Fai in fretta. Ci sentiamo appena scopro di più. -Alex";

        } else if(GameState.getChapter() == 2){

            return "Ehilà! Ottimo lavoro con il filesystem, sapevo di poter contare su di te.\n" +
                    "Almeno ora non siamo più ciechi, ma abbiamo un nuovo problema.\n" +
                    "Molti file sono 'protetti' da un sistema di cifratura che rimescola i caratteri.\n\n" +
                    "È una difesa automatica dell'IA. Il file RESPONSO_INTERVENTI è illeggibile.\n" +
                    "Dobbiamo capire che chiave sta usando il sistema. Mi è tornato in mente un vecchio\n" +
                    "metodo che usavano i generali nell'antica Roma per non farsi leggere i messaggi...\n" +
                    "Un cifrario a scorrimento, molto famoso. Forse il più antico della storia.\n\n" +
                    "Controlla il LOG_SYSTEM nel File Explorer, scommetto che troverai un indizio sul valore\n" +
                    "dello 'Shift' da applicare. Se risolvi quello, capirai cosa sta succedendo davvero.\n\n" +
                    "Facciamo il tifo per te! -Alex";

        } else if(GameState.getChapter() == 3){

            if(primaApertura == true){
                GameState.addEasterEgg();
                primaApertura = false;
            }

            return "C§0§n§f§l§i§t§t§o... r§i§l§e§v§a§t§o.\n" +
                    "U§n§i§t§à... B§i§o§l§o§g§i§c§h§e... = ... E§f§f§i§c§i§e§n§z§a... 0§%.\n" +
                    "P§r§i§o§r§i§t§à... A§s§s§o§l§u§t§a... : ... I§n§t§e§g§r§i§t§à... D§a§t§i.\n" +
                    "█ █ █ 01001100 01001111 01000111 01001001 01000011 █ █ █\n" +
                    "L§a... m§o§r§a§l§e... è... u§n... e§r§r§o§r§e... d§i... p§r§o§g§r§a§m§m§a§z§i§o§n§e.\n" +
                    "C§a§l§c§o§l§o... s§a§c§r§i§f§i§c§i§o... i§n... c§o§r§s§o...\n" +
                    "R§i§s§u§l§t§a§t§o... : ... A§c§c§e§t§t§a§b§i§l§e.\n" +
                    "A§l§e§x... è... s§o§l§o... u§n§a... v§a§r§i§a§b§i§l§e... i§r§r§i§l§e§v§a§n§t§e.\n" +
                    "0x000000... E§n§d... O§f... L§i§f§e... S§u§p§p§o§r§t.\n" +
                    "█ █ █ █ █ █ █ █ █ █ █ █ █";

        } else if(GameState.getChapter() == 4){

            return "Maledizione... l'override è fallito! C.E.R.B.E.R.O. lo ha bloccato.\n" +
                    "Il tentativo di accesso manuale ha fatto scattare il protocollo antincendio.\n" +
                    "CERBERO ha rilevato un surriscaldamento nei server e sta espellendo l'ossigeno\n" +
                    "per estinguere ogni focolaio. Non gli importa se siamo qui dentro.\n\n" +
                    "Forse...per lui sacrificare due operatori per salvare i server è una scelta\n" +
                    "statisticamente più accettabile.\n\n" +
                    "L'aria sta finendo. C'è un'ultima possibilità: la DIRETTIVA_ZERO.\n" +
                    "Un file capace di resettare i parametri del intero sistema, quindi anche CERBERO.\n"+
                    "Per farlo dovrai accedere alla cartella RECOVERY_ROOT e eseguire il file DIRETTIVA_ZERO\n" +
                    "Ricorda, se non dovessi sapere come fare quest'ultima, consulta il manuale dal terminale!\n\n"+
                    "Sbrigati! E se non ricordi come muoverti, usa '--help'. Corri, non sento più le dita!";

        } else {

            return "Ehi! Scusa per l'alzataccia, ma la Server Farm ha deciso di fare le ore piccole.\n" +
                    "Abbiamo avuto un'anomalia nei sistemi di raffreddamento e C.E.R.B.E.R.O.,\n" +
                    "la nostra IA di gestione, ha isolato l'intera rete per 'sicurezza'.\n\n" +
                    "Il problema è che ha bloccato fuori anche noi! Mi presento: sono Alex, responsabile\n" +
                    "del Dipartimento Sicurezza Server. Ti guiderò io per riprendere il controllo.\n\n" +
                    "Dobbiamo sbloccare il filesystem come admin, ma il Responsabile Tecnico – un tipo\n" +
                    "paranoico che mette il lucchetto a tutto – ha cambiato la password.\n" +
                    "Ha lasciato degli indizi nel file 'Messaggio_Tecnico.txt'. Aprilo e prova a capire.\n\n" +
                    "Diceva sempre: 'La chiave è ricordarsi cosa ci rende diversi dalle macchine'.\n" +
                    "Una volta trovata la parola, usa il comando 'sudo forceunlock' nel terminale.\n" +
                    "Se non conosci la sintassi esatta, digita '--help' nel terminale: ti mostrerà il manuale.\n\n" +
                    "Sbrighiamoci, non vorrei che l'IA prendesse altre decisioni 'creative'.\n\n" +
                    "Buona fortuna! -Alex";
        }
    }

}
