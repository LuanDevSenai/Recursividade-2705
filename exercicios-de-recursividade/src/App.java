public class App {
    public static void main(String[] args) {

        // ─────────────────────────────────────────────
        // Q01 - Fatorial
        // ─────────────────────────────────────────────
        System.out.println("=== Q01 - Fatorial ===");
        Q01_Fatorial q01 = new Q01_Fatorial();
        System.out.println("5! = " + q01.fatorial(5));
        System.out.println("0! = " + q01.fatorial(0));
        System.out.println("10! = " + q01.fatorial(10));

        // ─────────────────────────────────────────────
        // Q02 - Soma de Números Naturais
        // ─────────────────────────────────────────────
        System.out.println("\n=== Q02 - Soma de Números Naturais ===");
        Q02_SomaNaturais q02 = new Q02_SomaNaturais();
        System.out.println("Soma(5) = " + q02.soma(5));
        System.out.println("Soma(10) = " + q02.soma(10));

        // ─────────────────────────────────────────────
        // Q03 - Fibonacci
        // ─────────────────────────────────────────────
        System.out.println("\n=== Q03 - Fibonacci ===");
        Q03_Fibonacci q03 = new Q03_Fibonacci();
        System.out.print("Sequência (0 a 9): ");
        for (int i = 0; i <= 9; i++) {
            System.out.print(q03.fibonacci(i) + " ");
        }
        System.out.println();

        // ─────────────────────────────────────────────
        // Q04 - Potência
        // ─────────────────────────────────────────────
        System.out.println("\n=== Q04 - Potência ===");
        Q04_Potencia q04 = new Q04_Potencia();
        System.out.println("2^10 = " + q04.potencia(2, 10));
        System.out.println("3^4 = " + q04.potencia(3, 4));
        System.out.println("5^0 = " + q04.potencia(5, 0));

        // ─────────────────────────────────────────────
        // Q05 - Contagem Regressiva
        // ─────────────────────────────────────────────
        System.out.println("\n=== Q05 - Contagem Regressiva ===");
        Q05_ContagemRegressiva q05 = new Q05_ContagemRegressiva();
        q05.contagemRegressiva(5);

        // ─────────────────────────────────────────────
        // Q06 - Palíndromo
        // ─────────────────────────────────────────────
        System.out.println("\n=== Q06 - Palíndromo ===");
        Q06_Palindromo q06 = new Q06_Palindromo();
        System.out.println("\"arara\" é palíndromo? " + q06.isPalindromo("arara"));
        System.out.println("\"radar\" é palíndromo? " + q06.isPalindromo("radar"));
        System.out.println("\"java\" é palíndromo? " + q06.isPalindromo("java"));

        // ─────────────────────────────────────────────
        // Q07 - Inversão de String
        // ─────────────────────────────────────────────
        System.out.println("\n=== Q07 - Inversão de String ===");
        Q07_InversaoString q07 = new Q07_InversaoString();
        System.out.println("Inverter \"recursao\": " + q07.inverter("recursao"));
        System.out.println("Inverter \"Java\": " + q07.inverter("Java"));

        // ─────────────────────────────────────────────
        // Q08 - Multiplicação por Soma Sucessiva
        // ─────────────────────────────────────────────
        System.out.println("\n=== Q08 - Multiplicação por Soma Sucessiva ===");
        Q08_MultiplicacaoPorSoma q08 = new Q08_MultiplicacaoPorSoma();
        System.out.println("2 * 3 = " + q08.multiplicar(2, 3));
        System.out.println("5 * 4 = " + q08.multiplicar(5, 4));
        System.out.println("7 * 0 = " + q08.multiplicar(7, 0));

        // ─────────────────────────────────────────────
        // Q09 - Soma por Intervalo
        // ─────────────────────────────────────────────
        System.out.println("\n=== Q09 - Soma por Intervalo ===");
        Q09_SomaIntervalo q09 = new Q09_SomaIntervalo();
        System.out.println("Soma(1,4) = " + q09.somaIntervalo(1, 4));
        System.out.println("Soma(3,7) = " + q09.somaIntervalo(3, 7));

        // ─────────────────────────────────────────────
        // Q10 - Ordem Crescente
        // ─────────────────────────────────────────────
        System.out.println("\n=== Q10 - Ordem Crescente ===");
        Q10_OrdemCrescente q10 = new Q10_OrdemCrescente();
        q10.ordemCrescente(5);

        // ─────────────────────────────────────────────
        // Q11 - Operações em Vetor
        // ─────────────────────────────────────────────
        System.out.println("\n=== Q11 - Operações em Vetor ===");
        Q11_OperacoesVetor q11 = new Q11_OperacoesVetor();
        int[] vetor = {3, 7, 1, 9, 5, 2, 8, 4, 6, 10};
        System.out.print("Vetor: ");
        for (int v : vetor) System.out.print(v + " ");
        System.out.println();
        System.out.println("a) Soma: " + q11.somarVetor(vetor, 0));
        System.out.println("b) Máximo: " + q11.maximo(vetor, 0));
        System.out.println("c) Mínimo: " + q11.minimo(vetor, 0));
        System.out.println("d) Média: " + q11.media(vetor));

        // ─────────────────────────────────────────────
        // Q12 - Matrizes 3x3
        // ─────────────────────────────────────────────
        System.out.println("\n=== Q12 - Matrizes 3x3 ===");
        Q12_Matrizes q12 = new Q12_Matrizes();

        int[][] simetrica = {
            {1, 2, 3},
            {2, 5, 6},
            {3, 6, 9}
        };

        int[][] assimetrica = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("a) Matriz simétrica é simétrica? " + q12.isSimetrica(simetrica, 0, 0));
        System.out.println("a) Matriz assimétrica é simétrica? " + q12.isSimetrica(assimetrica, 0, 0));

        int[][] transposta = new int[3][3];
        q12.transpor(assimetrica, transposta, 0, 0);
        System.out.println("b) Transposta de:");
        imprimirMatriz(assimetrica);
        System.out.println("Resultado:");
        imprimirMatriz(transposta);
    }

    static void imprimirMatriz(int[][] m) {
        for (int[] linha : m) {
            for (int v : linha) System.out.printf("%4d", v);
            System.out.println();
        }
    }
}
