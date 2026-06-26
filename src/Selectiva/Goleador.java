package Selectiva;

import java.util.Scanner;

public class Goleador {
    public static void main(String[] args) {
        Scanner entradaDatos = new Scanner(System.in);
        System.out.println("ingrese su nombre: ");
        String nombre = entradaDatos.nextLine();

        System.out.println("ingrese el numero de goles que tienes");
        int goles = entradaDatos.nextInt();

        if (goles >= 6){
            System.out.println(nombre + ": es GOLEADOR");
        }else {
            System.out.println(nombre + ": es NO GOLEADOR");
        }

        entradaDatos.close();
    }
}
