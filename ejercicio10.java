package ejerciciosFinales;
//Solicita al usuario un número real y calcula su raíz cuadrada. Implementa el programa
//utilizando el nombre cualificado de las clases, en lugar de utilizar ninguna importación.

public class ejercicio10 {

    public static void main(String[] args) {

        java.util.Scanner sc = new java.util.Scanner(System.in); // nombre cualificado sin usar import en la parte superior 

        System.out.println("Introduce un número real: ");
        double numero = sc.nextDouble();

        double raiz = java.lang.Math.sqrt(numero); // Nombre cualificado completo: paquete + clase.

        System.out.println("La raíz cuadrada de " + numero + " es: " + raiz);

        sc.close();
        
    }
}
