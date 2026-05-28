public class Q07_InversaoString {
    public String inverter(String s) {
        if (s.isEmpty()) return s;
        return inverter(s.substring(1)) + s.charAt(0);
    }
}
