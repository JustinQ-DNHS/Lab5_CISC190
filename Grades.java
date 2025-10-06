import java.util.Scanner;
import java.io.*;
/**
* Program Description
* 1) Recieve input location
* 2) Recieve output location
* 3) Process data within input and write to output
*
* @author Justin Quach
* @version v1.0
* @since date
*/
public class Grades{ //Remove _Starter.
    public static void main (String[] args) throws IOException {
        String inFile, outFile;
        inFile = getInFile();
        outFile = getOutFile();
        processFile(inFile, outFile);
    }//end main
/**
* Uses Scanner to get and return input file name
* @return name of file from Scanner //NOTE - Description only for return
*/
    public static String getInFile(){
        String fileName;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the name of the input file (ie input.txt)");
        fileName = input.next();
        File fileData = new File(fileName);
        while (!fileData.exists()) {
            System.out.println("Enter the name of the input file (ie input.txt)");
            fileName = input.nextLine();
            fileData = new File(fileName);
        }
        return fileName;
    }
/**
* Uses Scanner to get and return output file name
* @return name of output file from Scanner
*/
    public static String getOutFile() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the name of the output file (ie output.txt)");
        return input.nextLine();
    }
/**
* Processes data into, total count for each letter grade, max score, min score, avg from the
* input file and compiles into output file
* @param inFile Input file string name
* @param outFile Output file string name
*/
public static void processFile(String inFile, String outFile) throws IOException {
    // Declare vars
    int number, A, B, C, D, F, min, max, total, count, set = 0;
    double avg;
    File inputFile = new File(inFile);
    Scanner fileInput = new Scanner(inputFile);
    PrintWriter output = new PrintWriter(outFile);
    while (fileInput.hasNextLine()) {
        A = 0; B = 0; C = 0; D = 0; F = 0;
        avg = 0.0;
        number = fileInput.nextInt();
        min = number; max = number;
        total = 0; count = 0;
        while (number != -1) {
            if (number < min) {
                min = number;
            }
            if (number > max) {
                max = number;
            }
            count++;
            total += number;
            if (number < 60) {
                F++;
            } else if (number < 70) {
                D++;
            } else if (number < 80) {
                C++;
            } else if (number < 90) {
                B++;
            } else {
                A++;
            }
            number = fileInput.nextInt();
        }
        output.println("Set " + set + " of grades calculated");
        set++;
        if (count == 0) {
            output.println("No grades to average");
        } else {
            output.println("Number of As: " + A);
            output.println("Number of Bs: " + B);
            output.println("Number of Cs: " + C);
            output.println("Number of Ds: " + D);
            output.println("Number of Fs: " + F);
            output.println("The high score was: " + max);
            output.println("The low score was: " + min);
            avg = (double)total / count;
            output.printf("The avg score is: %.1f\n", avg);
        }
    }
    System.out.println("Grade processing is completed");
    System.out.println("You can retrieve the output file at " + outFile);
    fileInput.close();
    output.close();
}
}//end Grades class