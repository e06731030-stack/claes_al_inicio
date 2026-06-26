package Scanner;

import java.util.Scanner;

public class Ejercicio01 {
    public static void main(String[] args) {
        System.out.println("Haciendo uso del objeto scanner 2026");

        // llamando al objeto scanner
        Scanner Ejercio01 = new Scanner(System.in);

        // en PSINT escribir
        System.out.println("ingrese su peso en Kg");
        // en PSINT leer
        double peso = Ejercio01.nextDouble();

        // en PSINT escribir
        System.out.println("ingrese su talla en cm");
        // en PSINT leer
        double talla = Ejercio01.nextDouble();

        // proceso de la operacion
        double calcular_IMC = peso / (talla * talla);
        double calcular_IMC2 = peso / (Math.pow(talla,2));

        // salida de datos
        System.out.println(" tu IMC es: " + calcular_IMC);
        System.out.println(" tu IMC es: " + calcular_IMC2);
        Ejercio01.close();


    }
}
