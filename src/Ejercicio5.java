package src;

public class Ejercicio5 {
    public static String aBinario(int n){
        if (n < 2){
            return Integer.toString(n);
        }
        return aBinario(n / 2) + (n % 2);
    }
    

    public static void main(String[] args) {
        int numero = 13;
        System.out.println("El número " + numero + " en binario es: " + aBinario(numero));
    }
}
