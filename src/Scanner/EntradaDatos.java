package Scanner;

import java.util.Scanner;

public class EntradaDatos {
    public static void main(String[] args) {
        System.out.println("Haciendo uso del objeto scanner 2026");

        // llamando al objeto scanner
        Scanner entradaDatos = new Scanner(System.in);

        // en PSINT escribir
        System.out.println("ingrese el primer numero");
        // en PSINT leer
        int numero1 = entradaDatos.nextInt();

        // en PSINT escribir
        System.out.println("ingrese el segundo numero");
        // en PSINT leer
        int numero2 = entradaDatos.nextInt();

        // proceso de la operacion
        int calcularResultado = numero1 + numero2;

        // salida de datos
        System.out.println("el total es: " + calcularResultado);
        entradaDatos.close();

    }
}
