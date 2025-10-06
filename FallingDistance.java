import java.util.Scanner;
/**
* Program Description
* 1) Initiates acceleratioin
* 2) Recieves input for number of seconds object has fallen
* 3) Calculates total distance fallen for each second up until time
* 4) Outputs information in table form
*
* @author Justin Quach
* @version v1.0
* @since 10/5/25
*/
public class FallingDistance {
    public static final double ACCELERATION = 9.8;
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        double distance;
        int numOfSecs;
        System.out.print("How many seconds to compute: ");
        numOfSecs = input.nextInt();
        System.out.println("Time (secs)\t\tDistance (m)");
        System.out.println("==========\t\t==========");
        for (int i = 1; i <= numOfSecs; i++) {
            distance = getDistance(i);
            System.out.printf("%d\t\t\t%.1f\n", i, distance);
        }
    } //end main
    /**
    * Gets the distance fallen in the time given
    * @param seconds Total seconds falling
    * @return Returns a double which represents the distance fallen in meters
    */
    public static double getDistance(int seconds) {
        return 0.5*ACCELERATION*Math.pow(seconds,2);
    }
}//end class
