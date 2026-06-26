package operadores;

public class Ejercicio01 {
    public static void main(String[] args) {

        // entra de datos
        double peso = 52.20;
        double talla = 1.62;
        String nombrePaciente = "yanpier";

        // proceso de datos
        double calcular_IMC = peso / (talla * talla);

        // impresion de resultado
        System.out.println(nombrePaciente + " tu IMC es: " + calcular_IMC);

    }
}
