package operadores;

public class Comparacion {
    public static void main(String[] args) {
        // operadores de comparacion o relacionales
        int numero1 = 10;
        int numero2 = 10;
        int numero3 = 50;

        System.out.println(numero1 == numero2);

        boolean igualdad = numero1 == numero2;
        System.out.println("la comparacion es: " + igualdad);

        // diferencia
        boolean diferencia = numero1 != numero3;
        System.out.println("la comparacion es: " + diferencia);

        // mayor y menor
        boolean esMayor = numero1 > numero3;
        System.out.println("la comparacion si es mayor: " + esMayor);

        boolean esMenor = numero1 < numero3;
        System.out.println("la comparacion si es mayor: " + esMenor);

    }
}
