import java.util.ArrayList;
import java.util.Scanner;

public class NombresEj2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> nombres = new ArrayList<>();

        System.out.print("¿cuantos nombres vas a ingresar? : ");
        int cantidad = Integer.parseInt(sc.nextLine());

        String[] repetir = new String[cantidad]; 
        for (String vuelta : repetir) {
            System.out.print("Nombre: ");
            nombres.add(sc.nextLine());
        }

        System.out.println("Lista actual:");
        for (String n : nombres) {
            System.out.println(n);
        }

        System.out.print("¿Que posición quieres eliminar? : ");
        int posicion = Integer.parseInt(sc.nextLine());

        if (posicion >= 0 && posicion < nombres.size()) {
            nombres.remove(posicion);
        } else {
            System.out.println("Esa posicion no existe");
        }

        System.out.println("lista final:");
        for (String n : nombres) {
            System.out.println(n);
        }
    }
}