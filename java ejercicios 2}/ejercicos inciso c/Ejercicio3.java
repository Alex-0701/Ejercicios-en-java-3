import java.io.*;
import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            FileWriter fw = new FileWriter("Restaurants.csv", true);
            PrintWriter pw = new PrintWriter(fw);

            System.out.println("Ingrese codigo postal:");
            String cp = sc.nextLine();

            System.out.println("Ingrese nombre del restaurante:");
            String nombre = sc.nextLine();

            System.out.println("Ingrese ciudad:");
            String ciudad = sc.nextLine();

            pw.println(cp + "," + nombre + "," + ciudad);

            pw.close();
            System.out.println("Datos guardados");

        } catch (Exception e) {
            System.out.println("Error al escribir");
        }

        sc.close();
    }
}