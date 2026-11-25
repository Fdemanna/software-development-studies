package ejerciciosFinales;

/* Solicita al usuario tres distancias:
▪ La primera, medida en milímetros.
▪ La segunda, medida en centímetros.
▪ La última, medida en metros.
Diseña un programa que muestre la suma de las tres longitudes introducidas (medida en
centímetros).*/
import java.util.Scanner;

public class ejercicio7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce la primera distancia en milimetros: ");
        double mm = sc.nextDouble();

        System.out.println("Introduce la segunda distancia en centimetros: ");
        double cm = sc.nextDouble();

        System.out.println("Introduce la tercera distancia en metros: ");
        double metros = sc.nextDouble();

        double totalCm = (mm / 10) + (metros * 100) + cm;

        System.out.println("La suma de las tres medidas es: " + totalCm + " CM");
        
        sc.close();

    }
}
