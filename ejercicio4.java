package ejerciciosFinales;

import java.util.Scanner;

/*Crea un programa que pida la base y la altura de un triángulo y muestre su área.*/
public class ejercicio4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce la base del triangulo :");
        int base = sc.nextInt();

        System.out.println("Introduce la altura del triangulo:");
        int altura = sc.nextInt();

        int area = (base * altura) / 2;

        System.out.println("La  base del triangulo es: " + area);

        sc.close();

    }

}
