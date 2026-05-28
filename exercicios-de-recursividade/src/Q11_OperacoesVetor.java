public class Q11_OperacoesVetor {

    // a) Soma dos elementos
    public int somarVetor(int[] v, int i) {
        if (i == v.length) return 0;
        return v[i] + somarVetor(v, i + 1);
    }

    // b) Máximo
    public int maximo(int[] v, int i) {
        if (i == v.length - 1) return v[i];
        int maxResto = maximo(v, i + 1);
        return v[i] > maxResto ? v[i] : maxResto;
    }

    // c) Mínimo
    public int minimo(int[] v, int i) {
        if (i == v.length - 1) return v[i];
        int minResto = minimo(v, i + 1);
        return v[i] < minResto ? v[i] : minResto;
    }

    // d) Média
    public double media(int[] v) {
        return (double) somarVetor(v, 0) / v.length;
    }
}
