package Selectiva;

import java.util.Scanner;

public class Sueldo_Trabajador {
    public static void main(String[] args) {
        Scanner entradaDatos = new Scanner(System.in);
        System.out.println("ingrese una de las categorias 1, 2, 3, 4");
        int categorias = entradaDatos.nextInt();

        System.out.println("ingrese el sueldo del trabajador");
        double sueldo = entradaDatos.nextDouble();
        double nuevoSueldo = 0;

        switch (categorias){
            case 1:
                System.out.println("el aumento es el 15%");
                nuevoSueldo = sueldo * 1.15;

                break;
            case 2:
                System.out.println("el aumento es el 10%");
                nuevoSueldo = sueldo * 1.10;
                break;
            case 3:
                System.out.println("el aumento es el 8%");
                nuevoSueldo = sueldo * 1.08;
                break;
            case 4:
                System.out.println("el aumento es el 7%");
                nuevoSueldo = sueldo * 1.07;
                break;
            default:
                System.out.println("la categoria que ingresaste no existe");
        }
        System.out.println("la categoria es: " + categorias);
        System.out.println("el sueldo con aumento es: " + nuevoSueldo);

        entradaDatos.close();


    }
}
