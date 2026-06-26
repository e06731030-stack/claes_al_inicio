package Selectiva;

import java.util.Scanner;

public class Par_Impar {
    public static void main(String[] args) {
        Scanner entraDatos = new Scanner(System.in);

        System.out.println("ingrese un numero");
        int numero = entraDatos.nextInt();

        if (numero % 2 == 0){
            System.out.println(numero + ": El numero es par");
        } else{
            System.out.println(numero + "El numero es impar");
        }

        entraDatos.close();
    }
}
