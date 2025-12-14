//  for ( init ; expression ; increment ){}



public class _1_for_loop {
    public static void main(String[] args){
        for (int counter = 1; counter <= 5; counter++){
            System.out.println(counter);
        }
//        System.out.println("10000 at 2% interest = "+ calculateInterest(10000.00,2) );
//        System.out.println("10000 at 3% interest = "+ calculateInterest(10000.00,3) );
//        System.out.println("10000 at 4% interest = "+ calculateInterest(10000.00,4) );
//        System.out.println("10000 at 5% interest = "+ calculateInterest(10000.00,5) );

        for ( double rate = 2.0; rate <= 5.0; rate++ ){
            System.out.println("10000 at "+ (int)rate + "% interest = "+ calculateInterest(10000.00,rate) );

        }
    }

    public static double calculateInterest(double amount, double interestRate){
        return (amount * (interestRate / 100 )) ;
    }
}
