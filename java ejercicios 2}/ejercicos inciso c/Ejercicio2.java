import java.io.*;

public class Ejercicio2 {

    public static void main(String[] args) {

        try {
            BufferedReader br = new BufferedReader(new FileReader("Restaurants.csv"));
            String linea;

            while ((linea = br.readLine()) != null) {

                String datos[] = linea.split(",");

                if (datos.length > 0) {
                    String codigoPostal = datos[0];

                    if (codigoPostal.startsWith("6")) {
                        System.out.println(linea);
                    }
                }
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error al leer el archivo");
        }
    }
}