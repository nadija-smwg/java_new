public class _8_even_num {
    public static void main(String[] args) {
//        int sum = 0;
//        for (int i = 5; i <= 20; i++){
//            if (isEvenNumber(i)) {
//                if (i != 20) {System.out.print(i + ", "); }
//                else{ System.out.print(i); }
//
//                sum += i;
//            }
//
//        }
//        System.out.println("\nsum = "+ sum);

        int number = 5;
        int finishNum = 20;
        int oddCount = 0;
        int evenCount = 0;
        while(number <= finishNum){
            if (isEvenNumber(number)) {
                evenCount++ ;
                if (number != 20) {
                    System.out.print(number + ", ");
                } else {
                    System.out.print(number);
                }
            }else {
                oddCount++;
            }
            number++ ;
        }
        System.out.println("\noddCount = " + oddCount);
        System.out.println("evenCount = " + evenCount);
    }
    public static boolean isEvenNumber(int num){
        if (num % 2 == 0){
            return true;
        }return false;
    }
}
