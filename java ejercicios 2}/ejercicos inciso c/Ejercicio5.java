import java.io.File;
import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese la ruta del archivo a eliminar:");
        String ruta = sc.nextLine();

        File archivo = new File(ruta);

        if (archivo.exists()) {
            if (archivo.delete()) {
                System.out.println("Archivo eliminado correctamente");
            } else {
                System.out.println("No se pudo eliminar");
            }
        } else {
            System.out.println("El archivo no existe");
        }

        sc.close();
    }
}