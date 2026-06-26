package Selectiva;

import java.util.Scanner;

public class Ejercicio01 {
    public static void main(String[] args) {
        // creer un algoritmo que permita evaluar el usuario y la contraseña son correctios para ingresar a un sistema

        String usuario = "Juan";
        String clave = "123456";

        if (usuario == "juan"){
            System.out.println("Bienvenido al sistema");
        }else {
            System.out.println("usuario es Incorrecto");
        }

        if (clave == "123456"){
            System.out.println("Bienvenido al sistema");
        }else{
            System.out.println("clave es Incorrecto");
        }

    }
}
