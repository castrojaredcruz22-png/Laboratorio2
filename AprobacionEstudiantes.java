import java.util.Scanner;

public class AprobacionEstudiantes {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la nota del estudiante: ");
        double nota = teclado.nextDouble();

        if (nota >= 90) {
            System.out.println("Excelente");
        } else if (nota >= 80) {
            System.out.println("Bueno");
        } else if (nota >= 70) {
            System.out.println("Regular");
        } else {
            System.out.println("Reprobado");
        }

        teclado.close();
    }
} 
    

