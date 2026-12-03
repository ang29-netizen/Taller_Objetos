import java.util.ArrayList;
import java.util.Scanner;

public class Eje6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Estudiante2> lista = new ArrayList<>();

        System.out.println("Jornada: 1 = MANANA, 2 = TARDE, 3 = NOCHE");

        System.out.println("Nombre del estudiante 1:");
        Estudiante2 e1 = new Estudiante2();
        e1.nombre = sc.nextLine();
        System.out.println("Jornada (1, 2 o 3):");
        String op1 = sc.nextLine();
        if (op1.equals("1")) {
            e1.jornada = Jornada.MANANA;
        } else if (op1.equals("2")) {
            e1.jornada = Jornada.TARDE;
        } else {
            e1.jornada = Jornada.NOCHE;
        }
        lista.add(e1);

        System.out.println("Nombre del estudiante 2:");
        Estudiante2 e2 = new Estudiante2();
        e2.nombre = sc.nextLine();
        System.out.println("Jornada (1, 2 o 3):");
        String op2 = sc.nextLine();
        if (op2.equals("1")) {
            e2.jornada = Jornada.MANANA;
        } else if (op2.equals("2")) {
            e2.jornada = Jornada.TARDE;
        } else {
            e2.jornada = Jornada.NOCHE;
        }
        lista.add(e2);

        System.out.println("Nombre del estudiante 3:");
        Estudiante2 e3 = new Estudiante2();
        e3.nombre = sc.nextLine();
        System.out.println("Jornada (1, 2 o 3):");
        String op3 = sc.nextLine();
        if (op3.equals("1")) {
            e3.jornada = Jornada.MANANA;
        } else if (op3.equals("2")) {
            e3.jornada = Jornada.TARDE;
        } else {
            e3.jornada = Jornada.NOCHE;
        }
        lista.add(e3);

        System.out.println("Estudiantes de la jornada TARDE:");
        for (Estudiante2 e : lista) {
            if (e.jornada == Jornada.TARDE) {
                System.out.println(e.nombre);
            }
        }
    }
}