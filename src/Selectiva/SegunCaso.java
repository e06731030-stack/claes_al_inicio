package Selectiva;

import java.util.Scanner;

public class SegunCaso {
    public static void main(String[] args) {
        Scanner menuOpciones = new Scanner(System.in);
        System.out.println("Escriba una de las opciones A, B, C, D");
        String opciones = menuOpciones.nextLine().toUpperCase();

        System.out.println("Ingrese numero1");
        int numero1 = menuOpciones.nextInt();
        System.out.println("Ingrese numero2");
        int numero2 = menuOpciones.nextInt();


        switch (opciones){
            case "A":
                System.out.println("Sumar");
                int suma = numero1 + numero2;
                System.out.println("La suma es: " + suma);
                break;
            case "B":
                System.out.println("Restar");
                int resta = numero1 - numero2;
                System.out.println("La suma es: " + resta);
                break;
            case "C":
                System.out.println("Multiplicar");
                int multiplicacion = numero1 * numero2;
                System.out.println("La suma es: " + multiplicacion);
                break;
            case "D":
                System.out.println("Dividir");
                int division = numero1 / numero2;
                System.out.println("La suma es: " + division);
                break;
            default:
                System.out.println("La opcion que has ingresado no existe");
        }

        menuOpciones.close();
    }
}
