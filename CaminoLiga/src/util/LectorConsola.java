package util;

import java.util.Scanner;

public class LectorConsola {

    // Método para pedir un número entero y validar que esté dentro del rango indicado
    public static int pedirEntero(Scanner sc, String mensaje, int minimo, int maximo) {

        int numero;

        System.out.print(mensaje);

        while (!sc.hasNextInt()) {
            System.out.println("Debes introducir un número válido.");
            sc.next();
            System.out.print(mensaje);
        }

        numero = sc.nextInt();
        sc.nextLine(); // Limpiar búfer

        while (numero < minimo || numero > maximo) {
            System.out.println("Número incorrecto. Introduce un número entre " + minimo + " y " + maximo + ".");
            System.out.print(mensaje);

            while (!sc.hasNextInt()) {
                System.out.println("Debes introducir un número válido.");
                sc.next();
                System.out.print(mensaje);
            }

            numero = sc.nextInt();
            sc.nextLine(); // Limpiar búfer
        }

        return numero;
    }
}
