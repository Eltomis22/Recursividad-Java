package src;

public class Ejercicio8 {
    public static boolean buscar(int[] arreglo, int indice, int valor){
        if (indice == arreglo.length){
            return false;
        }
        if (arreglo[indice] == valor){
            return true;
        }

        return buscar(arreglo, indice + 1, valor);
    }


    public static void main(String[] args) {
        int [] arreglo = {3, 5, 7, 9};
        int buscar = 7;

        System.out.println("Arreglo: [3, 5, 7, 9]");
        System.out.println("¿Contiene el valor " + buscar + "? ->" + buscar(arreglo, 0, buscar));

    }
}
