package Selectiva;

import java.util.Scanner;

public class Multiples {
    public static void main(String[] args) {
        //SINTAXIS de DESICIONES MULTIPLES
        /*
        if (condicion a evaluar) {entonces
            // bloque de instruciones
        }else if (condicion a evaluar){
            // bloque de instruciones
        }else if (condicion a evaluar){
            // blowue de instruciones
        }else if (condicion a evaluar){
            // blowue de instruciones
        }else{
           // instruccion si en el caso no se ha cumplido la condicion
         */

        // se pide crear un algoritmo para evaluar el ciclo de vida de una persona segun su edad}
        Scanner entradaDatos = new Scanner(System.in);

        System.out.println("ingrese una edad valida");
        int edad = entradaDatos.nextInt();

        if (edad < 0){
            System.out.println("Edad no valida");
        }else if (edad < 12){
            System.out.println("Eres un Niño");

        }else if (edad < 25) {
            System.out.println("Eres un Adolescente");

        }else if (edad < 35) {
            System.out.println("Estas en la etapa de la Juventud");

        }else if (edad < 60) {
            System.out.println("Eres un Adulto");

        }else {
            System.out.println("Eres una persona de pension 65");
        }
        entradaDatos.close();


    }
}
