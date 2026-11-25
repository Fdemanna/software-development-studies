package ejerciciosFinales;
/*
Pide dos números al usuario: a y b. Deberá mostrarse true si ambos números son iguales
y false en caso contrario.
*/

import java.util.Scanner;

public class ejercicio11 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Introduce un numero: ");
        int numero = sc.nextInt();
        
        System.out.println("Introduce un segundo numero: ");
        int numero2 = sc.nextInt();
        
        boolean igualdad = (numero == numero2) ? true : false;
        
        System.out.println("la igualdad es: " + igualdad );
        
        sc.close();
        
        
    }
}