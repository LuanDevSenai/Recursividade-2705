public class Q09_SomaIntervalo {
    public int somaIntervalo(int n, int m) {
        if (n == m) return m;
        return n + somaIntervalo(n + 1, m);
    }
}
