package exercicios.exercicio1;

import java.math.BigInteger;

public class FatorialRecursivo {

    public static BigInteger fatorial(int n) {
        if (n == 0 || n == 1) {
            return BigInteger.ONE;
        }
        return BigInteger.valueOf(n).multiply(fatorial(n - 1));
    }

    public static void main(String[] args) {
        System.out.println(fatorial(3));
        System.out.println(fatorial(7));
    }
}

