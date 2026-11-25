package ejerciciosFinales;

/*Diseña una aplicación que solicite al usuario que introduzca una cantidad de segundos. La
aplicación debe mostrar cuántas horas, minutos y segundos hay en el número de segundos
introducidos por el usuario.*/
import java.util.Scanner;

public class ejercicio6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce la cantidad de segundos: ");
        int segundos = sc.nextInt();

        int horas = segundos / 3600;

        int segundosRestantes = segundos % 3600;

        int minutos = segundosRestantes / 60;

        int segundosFinales = segundosRestantes % 60;

        System.out.println("Horas: " + horas);
        System.out.println("Minutos: " + minutos);
        System.out.println("Segundos: " + segundosFinales);
        
        sc.close();

    }
}
