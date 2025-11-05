package src;

/*
 * Escriba una función recursiva que 
 * calcule cuántos dígitos tiene un número entero positivo.
 * Ejemplo: 12345 → 5.
 */

public class Ejercicio1 {
    public static void main(String[] args) {
        int numero = 12345;
        int cantidadDigitos = contarDigitos(numero);
        System.out.println("El número " + numero + " tiene " + cantidadDigitos + " dígitos.");
    }    
    public static int contarDigitos(int numero) {
        // Caso base: si el número es menor que 10, tiene 1 dígito
        if (numero < 10) {
            return 1;
        } else {
            // Llamada recursiva: dividir el número entre 10 y sumar 1
            return 1 + contarDigitos(numero / 10);
        }
    }
}
