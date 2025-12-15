public class _9_digit_sum_method2 {
    public static void main(String[] args) {

        System.out.println("The sum of the digits in number 1234 = " + sumDigits(1234));
        System.out.println("The sum of the digits in number -125 = " + sumDigits(-125));
        System.out.println("The sum of the digits in number 4 = " + sumDigits(4));
        System.out.println("The sum of the digits in number 32123 = " + sumDigits(32123));

    }
    public static int sumDigits(int number) {
        if (number < 0) {
            return -1;
        } else if (number <= 9) {
            return number;

        }else {
            int sum = 0;
            while (number > 9) {
                sum += (number % 10);
                number = number / 10;
            }
            sum += number;

            
            return sum;
        }
    }
}
