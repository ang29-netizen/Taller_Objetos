import java.util.Scanner;

public class Ej5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Curso curso = new Curso();

        System.out.print("Nombre del curso: ");
        curso.nombre = sc.nextLine();

        System.out.print("¿Cuántos estudiantes vas a ingresar?: ");
        int cantidad = Integer.parseInt(sc.nextLine());

        String[] repetir = new String[cantidad];
        for (String vuelta : repetir) {
            System.out.print("Nombre del estudiante: ");
            Estudiante e = new Estudiante();
            e.nombre = sc.nextLine();
            curso.estudiantes.add(e);
        }

        System.out.println("Curso: " + curso.nombre);
        for (Estudiante e : curso.estudiantes) {
            System.out.println(e.nombre);
        }
    }
}
