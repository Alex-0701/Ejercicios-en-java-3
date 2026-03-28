import java.io.File;
import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese la ruta del archivo o carpeta:");
        String ruta = sc.nextLine();

        File archivo = new File(ruta);

        if (archivo.exists()) {
            System.out.println("El archivo SI existe");

            if (archivo.isDirectory()) {
                System.out.println("Es un directorio (carpeta)");
            } else {
                System.out.println("Es un archivo");

                System.out.println("Nombre: " + archivo.getName());
                System.out.println("Tamaño: " + archivo.length() + " bytes");
                System.out.println("Se puede leer: " + archivo.canRead());
                System.out.println("Se puede escribir: " + archivo.canWrite());
            }

        } else {
            System.out.println("El archivo NO existe");
        }

        sc.close();
    }
}