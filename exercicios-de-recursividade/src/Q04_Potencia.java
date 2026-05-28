public class Q04_Potencia {
    public double potencia(double x, int y) {
        if (y == 0) return 1;
        return x * potencia(x, y - 1);
    }
}
