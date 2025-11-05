package src;

import java.util.HashMap;

//version optimizada con memoization

public class FibonacciMemo{
    private static HashMap<Integer, Integer> memo = new HashMap<>();

    public static int fibonacci(int n){
        if (n == 0){return 0;}
        if (n == 1){return 1;}

        if (memo.containsKey(n)){
            return memo.get(n);
        }
        
        int resultado = fibonacci(n - 1) + fibonacci(n -2);
        memo.put(n, resultado);
        return resultado;
    }


    public static void main(String[] args) {
        int n = 40;
        System.out.println("El termino " + n + " de Fibonacci es: " + fibonacci(n));
    }
}


