package src;

public class Ejercicio2 {
    public static String invertir(String cadena){
        if (cadena == null || cadena.length() <= 1) {
            return cadena;  
        }
        return cadena.charAt(cadena.length() - 1) + invertir(cadena.substring(0, cadena.length() - 1));
    }


    public static void main(String[] args) {
        String texto = "recursivo";
        System.out.println("Texto original: " + texto);
        System.out.println("Texto invertido: " + invertir(texto));
    }

}
