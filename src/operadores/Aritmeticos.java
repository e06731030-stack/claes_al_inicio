package operadores;

import java.sql.SQLOutput;

public class Aritmeticos {
    public static void main(String[] args) {
        // usando operadores aritmeticos

        // entrada de datos
        int numero1 = 60;
        int numero2 = 580;

        // proceso de la operacion
        int sumar = numero1 + numero2;

        // salida de datos o impresion
        System.out.println(sumar);

        // ejemplos operadores
        int number1 = 50;
        int number2 = 20;
        int resta = number1 - number2;
        System.out.println(resta);

        // ejemplo de una multiplicacion
        double precio = 3.50;
        int cantidad = 5;
        double multiplicar = precio * cantidad;
        System.out.println(multiplicar);

        // ejemplo de una division
        int dato1 = 50;
        int dato2 = 10;
        int dividir = dato1 / dato2;
        System.out.println(dividir);

        // ejemplo de un residuo
        int cantidadManzanas = 13;
        int cantidadEstusiantes = 5;
        int calcularResiduo = cantidadManzanas % cantidadEstusiantes;
        System.out.println(calcularResiduo);
    }
}