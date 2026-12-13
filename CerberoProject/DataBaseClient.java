package org.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class DataBaseClient {

    public DataBaseClient(){}

    public static String eseguiQuery(String querySQL) {
        try {
            String queryEncoded = URLEncoder.encode(querySQL, "UTF-8");
            String indirizzo = "http://127.0.0.1/bridge.php?query=" + queryEncoded;

            URL url = new URL(indirizzo);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            // Leggiamo la risposta del PHP
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder risposta = new StringBuilder();
            String linea;

            while ((linea = reader.readLine()) != null) {
                risposta.append(linea).append("\n");
            }
            reader.close();

            return risposta.toString();

        } catch (Exception e) {
            return "ERRORE DI RETE: Impossibile contattare il server OmniaCore.\n" + e.getMessage();
        }
    }
}