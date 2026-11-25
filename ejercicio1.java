package ejerciciosFinales;

/*Un economista te ha encargado un programa para realizar cálculos con el IVA. La aplicación
debe solicitar la base imponible y el IVA que se debe aplicar. Muestra en pantalla el importe
correspondiente al IVA y al total.*/
import java.util.Scanner;

public class ejercicio1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca el monto imponible: ");
        double baseImponible = sc.nextDouble();

        System.out.println("Introduzca el IVA a aplicar: ");
        int iva = sc.nextInt();

        double importeIva = baseImponible * (iva / 100.0);

        double total = baseImponible + importeIva;

        System.out.println("----- Desgloce IVA -----");

        System.out.println("IVA (" + iva + "%) " + importeIva);

        System.out.println("Importe correspondiente: " + total + "€");

        sc.close();

    }
}
