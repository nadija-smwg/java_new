public class _9_digit_sum {
    public static void main(String[] args) {
        System.out.println(digitSum(4));
    }


    public static int digitSum(int num) {
        if (num <= 0) {
            return -1;
        }
        String word = String.valueOf(num);
        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            count += Character.getNumericValue(word.charAt(i));
            int value = count;
        }
        return count;
    }

}
