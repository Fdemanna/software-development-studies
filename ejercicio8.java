package ejerciciosFinales;

/* 
8. Un biólogo está realizando un estudio de distintas especies de invertebrados y necesita
una aplicación que le ayude a contabilizar el número de patas que tienen en total todos los
animales capturados durante una jornada de trabajo.
Para ello, ha solicitado que escribas una aplicación a la que hay que proporcionar:
▪ El número de hormigas capturadas (6 patas).
▪ El número de arañas capturadas (8 patas).
▪ El número de cochinillas capturadas (14 patas).
La aplicación debe mostrar el número total de patas.
 */
import java.util.Scanner;

public class ejercicio8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el numero de hormigas capturadas: ");

        int hormigas = sc.nextInt();

        int hormigasPatas = hormigas * 6;

        System.out.println("Introduce el numero de arañas capturadas: ");

        int aranas = sc.nextInt();

        int aranasPatas = aranas * 8;

        System.out.println("Introduce el numero de cochinillas capturadas: ");

        int cochinillas = sc.nextInt();

        int cochinillasPatas = cochinillas * 14;

        int totalPatas = hormigasPatas + aranasPatas + cochinillasPatas;

        System.out.println("El numero total de patas es " + totalPatas + " Patas");
        
        sc.close();

    }
}
