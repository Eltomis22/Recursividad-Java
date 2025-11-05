package src;

public class Ejercicio8Ordenado {
    public static boolean buscarBinario(int[] arreglo, int inicio, int fin, int valor){
        if(inicio > fin){
            return false;
        }

        int medio = (fin - inicio) / 2;
        
        if (arreglo[medio] == valor){
            return true;
        }

        if (valor < arreglo[medio]){
            return buscarBinario(arreglo, inicio, medio - 1,valor);
        }
        return buscarBinario(arreglo, medio + 1, fin, valor);
    }


    public static void main(String[] args) {
        int [] arreglo = {1, 3, 5, 7, 9, 11, 13};
        int buscar = 7;

        System.out.println("Arreglo: [1, 3, 5, 7, 9, 11, 13]");
        System.out.println("¿Contiene el valor " + buscar + "? ->" + buscarBinario(arreglo, 0, arreglo.length -1, buscar));
    }
}
