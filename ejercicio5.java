package ejerciciosFinales;

/* Dado el siguiente polinomio de segundo grado:
𝑦 = 𝑎𝑥2 + 𝑏𝑥 + 𝑐
crea un programa que pida los coeficientes a, b y c, así como el valor de x, y calcule el valor
correspondiente de y. */
import java.util.Scanner;

public class ejercicio5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el coeficiente a: ");
        int a = sc.nextInt();

        System.out.println("Introduce el coeficiente b: ");
        int b = sc.nextInt();

        System.out.println("Introduce el coeficiente c: ");
        int c = sc.nextInt();

        System.out.println("Introduce el valor de x: ");
        int x = sc.nextInt();

        int valorY = (a * (x * x)) + (b * x) + c;
        
        System.out.println("El valor de y es :" + valorY);
        
        sc.close();

    }
}
