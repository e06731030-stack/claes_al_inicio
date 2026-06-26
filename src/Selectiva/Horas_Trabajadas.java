package Selectiva;

import java.util.Scanner;

public class Horas_Trabajadas {
    public static void main(String[] args) {
        Scanner entradaDatos = new Scanner(System.in);
        System.out.println("ingrese una de las categorias 1, 2, 3, 4");
        int categorias = entradaDatos.nextInt();
        System.out.println("ingrese el sueldo del trabajador");
        double sueldo = entradaDatos.nextDouble();
        System.out.println("ingrese las horas extras trabajadas");
        double horas = entradaDatos.nextDouble();

        double horasextras = 0;


        switch (categorias){
            case 1:
                horasextras = horas * 30;
                horasextras = sueldo + horasextras;
                break;
            case 2:
                horasextras = horas * 38;
                horasextras = sueldo + horasextras;
                break;
            case 3:
                horasextras = horas * 50;
                horasextras = sueldo + horasextras;
                break;
            case 4:
                horasextras = horas * 70;
                horasextras = sueldo + horasextras;
                break;
            default:
                System.out.println("la categoria que ingresaste no existe");
        }
        System.out.println("la categoria es: " + categorias);
        System.out.println("el sueldo con aumento es: " + horasextras);

        entradaDatos.close();
    }
}
