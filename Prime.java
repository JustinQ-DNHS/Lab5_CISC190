import java.util.Scanner;
/**
* Program Description
* 1) Requests a number
* 2) Tests for whether its prime or not
* 3) Returns whether prime or not
* 4) Asks for another number
*
* @author Justin Quach
* @version v1.0
* @since 10/5/25
*/
public class Prime{ //Remove _Starter.
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        boolean isPrime;
        int number; // Number we testing
        String playAgain; // String to test to calc another number?
        do {
            System.out.println("Enter a whole number greater than 2" + 
                               "(ie 19) to test if prime");
            number = input.nextInt();
            isPrime = testForPrime(number);
            if (isPrime) {
                System.out.println(number + " is prime!");
            } else {
                System.out.println(number + " is not prime :(");
            }
            System.out.print("Do you want to test another number? (y/n) ");
            playAgain = input.next();
        } while (playAgain.toLowerCase().charAt(0) == 'y');
    }//end main
    /**
    * Checks if the number is prime
    * @param num Number to test if prime
    * @return Boolean, true if prime, otherwise returns false
    */
    public static boolean testForPrime(int num) {
        int inNumberSqRt = (int)Math.sqrt(num);
        boolean isPrimeMeth = true;
        for (int i = 2; isPrimeMeth && i <= inNumberSqRt; i++ ) {
            if (i * (num / i) == num) {
                isPrimeMeth = false;
            }
        }
        return isPrimeMeth;
    }
    //create an if to see if inNumber is divisible by i
    //if true set isPrimeMeth=?
}
