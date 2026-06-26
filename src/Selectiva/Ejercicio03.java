package Selectiva;

import java.util.Scanner;

public class Ejercicio03 {
    public static void main(String[] args) {
         /* se pide allar un algoritmo que permita incrementar el salrio de un trabajador
        si es menor a S/1000 tendra un incremento del 25%
        si es menor a 2500 tendra un incremento del 15%
        si es menor a 5000 tendra un incremento del 10%
        si es menor a 10000 tendra un incremento del 5%
         */

        Scanner entrada_Datos = new Scanner(System.in);
        System.out.println("ingrese el sueldo del trabajador");
        double sueldo = entrada_Datos.nextDouble();


        if (sueldo < 1000){
            double sueldoincrementado = sueldo * 0.25;
            double nuevosueldo = sueldo + sueldoincrementado;
            System.out.println("el nuevo sueldo incrementado del trabajador es: " + nuevosueldo);
        }else if (sueldo < 2500) {
            double sueldoincrementado = sueldo * 0.15;
            double nuevosueldo = sueldo + sueldoincrementado;
            System.out.println("el nuevo sueldo incrementado del trabajador es: " + nuevosueldo);
        }else if (sueldo < 5000) {
            double sueldoincrementado = sueldo * 0.10;
            double nuevosueldo = sueldo + sueldoincrementado;
            System.out.println("el nuevo sueldo incrementado del trabajador es: " + nuevosueldo);
        }else if (sueldo < 10000) {
            double sueldoincrementado = sueldo * 0.5;
            double nuevosueldo = sueldo + sueldoincrementado;
            System.out.println("el nuevo sueldo incrementado del trabajador es: " + nuevosueldo);
        }

        entrada_Datos.close();
    }
}
