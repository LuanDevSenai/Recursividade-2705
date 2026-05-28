public class Q12_Matrizes {

    // a) Verifica se a matriz é simétrica (M[i][j] == M[j][i])
    public boolean isSimetrica(int[][] m, int i, int j) {
        if (i >= m.length) return true;
        if (j >= m[i].length) return isSimetrica(m, i + 1, 0);
        if (m[i][j] != m[j][i]) return false;
        return isSimetrica(m, i, j + 1);
    }

    // b) Transposta: copia M[i][j] para T[j][i]
    public int[][] transpor(int[][] m, int[][] t, int i, int j) {
        if (i >= m.length) return t;
        if (j >= m[i].length) return transpor(m, t, i + 1, 0);
        t[j][i] = m[i][j];
        return transpor(m, t, i, j + 1);
    }
}
