public class Lista2Recursividade {
    //1
    public static long fib(int n) {
        if (n < 0) throw new IllegalArgumentException("n >= 0");
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }
    //2
    public class PotenciaRecursiva {

        public static double potencia(double a, int b) {
        if (b < 0) {
            throw new IllegalArgumentException("b >= 0");
        }
        if (b == 0) {
            return 1;
        }
        if (b % 2 == 0) {
            double metade = potencia(a, b / 2);
            return metade * metade;
        } else {
            return a * potencia(a, b - 1);
        }
    }
    //3
    public class SomaVetor {

        public static int soma(int[] v) {
            return somaRec(v, 0);
    }

    private static int somaRec(int[] v, int i) {
        if (i == v.length) {
            return 0;
        }
        return v[i] + somaRec(v, i + 1);
    }
    //4
    public class Palindromo {

        public static boolean ehPalindromo(String s) {
        s = s.toLowerCase();
            return verifica(s, 0, s.length() - 1);
    }

    private static boolean verifica(String s, int i, int j) {
        if (i >= j) {
            return true;
        }
        if (s.charAt(i) != s.charAt(j)) {
            return false;
        }
        return verifica(s, i + 1, j - 1);
    }
    //5
    public class InverterString {

        public static String inverte(String s) {
            if (s.isEmpty()) {
            return "";
        }
        return inverte(s.substring(1)) + s.charAt(0);
    }
    //6
    public class ContarOcorrencias {

        public static int contaOcorrencias(int[] v, int x) {
        return contaRec(v, x, 0);
    }

        private static int contaRec(int[] v, int x, int i) {
            if (i == v.length) {
            return 0;
        }
        return (v[i] == x ? 1 : 0) + contaRec(v, x, i + 1);
    }
    //7
    public class BuscaBinaria {

        public static int buscaBinaria(int[] v, int x) {
            return buscaRec(v, x, 0, v.length - 1);
    }

        private static int buscaRec(int[] v, int x, int inicio, int fim) {
           if (inicio > fim) {
            return -1;
           }
            int meio = (inicio + fim) / 2;
            if (v[meio] == x) {
            return meio;
            }
            if (x < v[meio]) {
            return buscaRec(v, x, inicio, meio - 1);
            } else {
            return buscaRec(v, x, meio + 1, fim);
        }
    }
    //8
    public class TorresDeHanoi {

        public static void hanoi(int n, char origem, char destino, char auxiliar) {
           if (n == 1) {
            System.out.println("Mover disco 1 de " + origem + " para " + destino);
            return;
        }
        hanoi(n - 1, origem, auxiliar, destino);
        System.out.println("Mover disco " + n + " de " + origem + " para " + destino);
        hanoi(n - 1, auxiliar, destino, origem);
    }
    //9
    public class Permutacoes {

        public static void permuta(String s) {
            permutaAux("", s);
    }

        private static void permutaAux(String prefixo, String sufixo) {
            if (sufixo.isEmpty()) {
              System.out.println(prefixo);
              return;
            }
            for (int i = 0; i < sufixo.length(); i++) {
            permutaAux(prefixo + sufixo.charAt(i), sufixo.substring(0, i) + sufixo.substring(i + 1));
            }
    }

}