public class _6_sum_of_odd {
    public static void main(String[] args) {
        System.out.println("sum = "+ sumOdd(1,100));
        System.out.println("sum = "+ sumOdd(-1,100));
        System.out.println("sum = "+ sumOdd(100,100));
        System.out.println("sum = "+ sumOdd(13,13));
        System.out.println("sum = "+ sumOdd(100,-100));
        System.out.println("sum = "+ sumOdd(100,1000));

    }
    public static boolean isOdd(int number){
        if ( number % 2 == 1 && number > 0) {
            return true ;
        }
        return false;
    }
    public static int sumOdd(int start, int end){
        int sum = 0 ;
        if ( start > end || start < 0 || end < 0){
            return -1;
        }
        if (isOdd(start) == false) {
            start++;
        }
        for (int x = start; x <= end; x += 2){
            sum+=x ;
        }
        return sum;
    }
}
