import java.io.*;

public class Ejercicio4 {

    public static void main(String[] args) {

        try {
            BufferedReader br = new BufferedReader(new FileReader("Restaurants.csv"));
            PrintWriter pw = new PrintWriter(new FileWriter("Restaurants2.csv"));

            String linea;

            while ((linea = br.readLine()) != null) {

                String datos[] = linea.split(",");

                if (datos.length > 0) {
                    if (!datos[0].startsWith("6")) {
                        pw.println(linea);
                    }
                }
            }

            br.close();
            pw.close();

            System.out.println("Archivo copiado correctamente");

        } catch (Exception e) {
            System.out.println("Error en el proceso");
        }
    }
}
