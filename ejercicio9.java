package ejerciciosFinales;

/*

Una empresa que gestiona un parque acuático te solicita una aplicación que les ayude a
calcular el importe que hay que cobrar en la taquilla por la compra de una serie de entradas
(cuyo número será introducido por el usuario).
Existen dos tipos de entrada: infantiles, que cuestan 15,50 €, y de adultos, que cuestan 20 €.
En el caso de que el importe total sea igual o superior a 100 €, se aplicará automáticamente
un bono descuento del 5 %.

 */
import java.util.Scanner;

public class ejercicio9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Hola, cuantas entradas infantiles que quiere comprar?");

        int entradasInfantiles = sc.nextInt();

        double infantilesTotal = (entradasInfantiles > 0) ? entradasInfantiles * 15.50 : 0;

        System.out.println("Ahora introduce el numero de entradas de adulto que quiere comprar?");

        int entradasAdultos = sc.nextInt();

        double adultosTotal = (entradasAdultos > 0) ? entradasAdultos * 20 : 0;

        double entradasTotal = infantilesTotal + adultosTotal;

        double totalDescuento = (entradasTotal >= 100) ? entradasTotal * 0.95 : entradasTotal;

        System.out.println("El total a pagar es: " + totalDescuento + "€");

        sc.close();

    }
}
