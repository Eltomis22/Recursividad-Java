package src;

public class Ejercicio3 {
    public static int sumar(int[] arreglo, int indice) {
        if (indice == arreglo.length) {
            return 0; 
        }
        return arreglo[indice] + sumar(arreglo, indice + 1);
    }


    public static int contar(int[] arreglo, int indice){
        if (indice == arreglo.length) {
            return 0; 
        }
        return 1 + contar(arreglo, indice + 1);
    }


    public static void main(String[] args) {
        int[] numeros = {2, 4, 6, 8};
        int suma = sumar(numeros, 0);
        int cantidad = contar(numeros, 0);
        double promedio = (double) suma / cantidad;
        System.out.println("Arreglo: [2, 4, 6, 8]");
        System.out.println("Suma de elementos: " + suma);
        System.out.println("Cantidad de elementos: " + cantidad);
        System.out.println("Promedio: " + promedio);
    }  
}
