import java.util.Scanner;
public class NotasEj1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿cuantas notas va  ingresar? :");
        int cantidad = Integer.parseInt(sc.nextLine());
        
        Integer[] notas = new Integer[cantidad];
        int posicion = 0;
        for (Integer casilla : notas) { 
            System.out.print("nota " + (posicion + 1) + ": ");
            notas[posicion] = Integer.parseInt(sc.nextLine());
            posicion++;
        }

        int mayor = notas[0];
        for (int nota : notas) {
            if (nota > mayor) {
                mayor = nota;
            }
        }
        System.out.println("La nota mas alta es: " + mayor);
    }
}