public class Q05_ContagemRegressiva {
    public void contagemRegressiva(int n) {
        if (n < 0) return;
        System.out.println(n);
        contagemRegressiva(n - 1);
    }
}
