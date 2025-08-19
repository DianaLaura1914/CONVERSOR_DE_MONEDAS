import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class Conversor {
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/02c8db76aadb9dca8852e051/latest/";

    public double convertir(Moneda de, Moneda a, double cantidad) {
        double tasa = obtenerTasaCambio(de.getCodigo(), a.getCodigo());
        return cantidad * tasa;
    }

    private double obtenerTasaCambio(String de, String a) {
        try {
            URL url = new URL(API_URL + de);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.connect();

            // Manejo de la respuesta
            if (conn.getResponseCode() != 200) {
                throw new RuntimeException("Error: " + conn.getResponseCode());
            }

            Scanner sc = new Scanner(url.openStream());
            StringBuilder respuesta = new StringBuilder();
            while (sc.hasNext()) {
                respuesta.append(sc.nextLine());
            }
            sc.close();

            // Procesar la respuesta JSON para obtener la tasa de cambio
            // (Implementar lógica para extraer la tasa de cambio del JSON)

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0; // Retornar la tasa de cambio obtenida
    }
}
