package Selectiva;

import java.util.Scanner;

public class Ejercicio04 {
    public static void main(String[] args) {
        Scanner entraDatos = new Scanner(System.in);
        System.out.println("ingrese su peso en Kg: ");
        double peso = entraDatos.nextDouble();

        System.out.println("ingrese su talla en CM: ");
        double talla = entraDatos.nextDouble();

        double IMC = peso / (talla * talla);
        System.out.println("su imc es: " + IMC);

        if (IMC < 18.5){
            System.out.println("Eres una persona bajo de peso");
        }else if (IMC >= 18.5 && IMC <= 24.7){
            System.out.println("Eres una persona con peso adecuado");
        }else if (IMC >= 25.0 && IMC <= 29.9){
            System.out.println("Eres una persona con sobrepeso");
        }else if(IMC >= 30.0 && IMC <= 34.9){
            System.out.println("Eres una persona que tiene obesidad grado1");
        }else if(IMC >= 35.0 && IMC <= 39.9){
            System.out.println("Eres una persona que tiene obesidad grado2");
        }else {
            System.out.println("Eres una persona que tiene obesidad grado2 extremo");
        }

        entraDatos.close();
    }
}
