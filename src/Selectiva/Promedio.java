package Selectiva;

import java.util.Scanner;

public class Promedio {
    public static void main(String[] args) {
        Scanner entraDatos = new Scanner(System.in);
        System.out.println("ingrese su promedio: ");
        int promedio = entraDatos.nextInt();

        if (promedio >= 18 && promedio <= 20){
            System.out.println("Tienes una calificacion Exelente");
        }else if (promedio >= 15 && promedio <= 17){
            System.out.println("Tienes una calificacion Buena");
        }else if (promedio >= 13 && promedio <= 14){
            System.out.println("Tienes una calificacion Regular");
        }else {
            System.out.println("Tienes una calificacion Deficiente");
        }

        entraDatos.close();


    }
}
