package org.example;

//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//------------------------------------------                       METODI STATO GIOCO                      ------------------------------------------//
//---------------------------------------------------------------------------------------------------------------------------------------------------//
//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\//


public class GameState {

    private static int chapter = 4;
    private static boolean eventoAttivo = false;
    private static int easterEggScoperti = 0;
    private static boolean direttivaZeroAbilitata = false;

    public static int getChapter() {
        return chapter;
    }

    public static void nextChapter() {
        chapter++;
    }

    public static boolean isEventoAttivo() {
        return eventoAttivo;
    }

    public static void setEventoAttivo(boolean value) {
        eventoAttivo = value;
    }

    public static void addEasterEgg() { easterEggScoperti++; }

    public static int getNumEasterEggScoperti() { return easterEggScoperti; }

    public static void setDirettivaAbilitata(boolean value) { direttivaZeroAbilitata = value; }

    public static boolean getDirettivaAbilitata() { return direttivaZeroAbilitata; }


}
