import java.util.ArrayList;
import java.util.List;

public class _4_prime_numbers2 {
    public static void main(String[] args){

//        for (int i=0 ; i <=20; i++) {
//            System.out.println(i + " is " + (isPrime(i) ? "" : "Not ") + "a prime number");
//        }
        List<Integer> prime = new ArrayList<>();
        for (int j=10; j<= 50; j++){
            if ( isPrime(j) ) {
                prime.add(j);
            }
        }
        System.out.println(prime);
    }

    public static boolean isPrime(int wholeNumber){
        if ( wholeNumber <= 2 ) {
            return (wholeNumber == 2);
        }
        for (int divisor = 2; divisor < Math.pow(wholeNumber,0.5); divisor++) {
            if (wholeNumber % divisor == 0){
                return false ;
            }
        }
        return true ;
    }
}
