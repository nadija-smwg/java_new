public class _2_for_loop2_dollar {
    public static void main(String[] args){

        for (double rate = 7.5 ; rate <= 10; rate += 0.25){
            double result = calculateInterest(100, rate);
            if  (result > 8.5) {
                break;
            }
            System.out.println("$100 at "+ rate + "% interest = $"+ result );
        }

    }
    public static double calculateInterest(double amount,double rate) {
        return (amount * (rate / 100 )) ;
    }


}
