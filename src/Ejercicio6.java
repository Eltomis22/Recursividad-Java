package src;

public class Ejercicio6 {
    public static boolean esPalindromo(String cadena){
        cadena = cadena.toLowerCase().replaceAll("\\s+", "");

        if (cadena.length() <= 1){
            return true;
        }

        if (cadena.charAt(0) != cadena.charAt(cadena.length() -1)){
            return false;
        }
        return esPalindromo(cadena.substring(1, cadena.length() -1));
    }
    public static void main(String[] args) {
        String palabra1 = "neuquen";
        String palabra2 = "informatica";
        System.out.println(palabra1 + " -> " + esPalindromo(palabra1));
        System.out.println(palabra2 + " -> " + esPalindromo(palabra2));
    }
}
