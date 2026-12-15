package lesson7;

public class Factorial {
    public static long calculate(int n) {
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("Число должно быть 0 до 20");
        }
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result = result * i;
        }
        return result;
    }
}
