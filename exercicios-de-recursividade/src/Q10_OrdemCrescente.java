public class Q10_OrdemCrescente {
    public void ordemCrescente(int n) {
        if (n < 0) return;
        ordemCrescente(n - 1);
        System.out.println(n);
    }
}
