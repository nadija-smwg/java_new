public class _3_prime_numbers {
    public static void main(String[] args) {
        calculate();

    }

    public static String calculate() {
        for (int i = 2; i <= 100; i++) {
            int count = 0;
            for (int j = 2; j <= Math.pow(i,0.5); j++) {
                if (i % j == 0) {
                    count++;
                    break;
                }
            }
            if (count == 0) {
                System.out.println(i);
            }


        }
        return "";
    }
}
