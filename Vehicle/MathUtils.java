public class MathUtils {
    public static int max(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static int factorial(int n) {
        int num = n;
        for (int i = n - 1; i > 0; i--) {
            num *= i;
        }
        return num;
    }
}
