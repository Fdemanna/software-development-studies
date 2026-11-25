package ejerciciosFinales;

import java.util.Scanner;

/*Modifica la Actividad 2 para que, indicando dos números n y m, diga qué cantidad hay que
sumarle a n para que sea múltiplo de m.*/
public class ejercicio3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un numero :");
        int numero = sc.nextInt();

        System.out.println("Introduce un segundo numero :");
        int numero2 = sc.nextInt();

        int resto = numero % numero2;
        int sumar = (resto == 0) ? 0 : numero2 - resto;

        System.out.println("La cantidad a sumar para que el numero sea multiplo de " + numero2 + " es: " + sumar);

        sc.close();
    }

}
