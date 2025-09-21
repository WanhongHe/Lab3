import java.util.Scanner;

/**
 * ProbChall_4 asks the user to input three exam scores,
 * 1) Prompt the user to enter 3 exam scores
 * 2) Compute the average as a double
 * 3) Use if-else-if to decide the letter grade
 * 4) Print the average (1 decimal place) and the grade
 *
 * @author WanhongHe
 * @version v1.0
 * @since 2025-09-20
 */
public class ProbChall4
{
    public static void main (String[] args){
        int exam1, exam2, exam3;   //int vars for 3 exams (ie exam1)
        double avg;   //double var for avg
        char grade;   //char var for grade    

        Scanner keyboard = new Scanner(System.in);   //get user input for each exam via Scanner.  

        System.out.print("Enter exam score #1: ");
        exam1 = keyboard.nextInt();
        System.out.print("Enter exam score #2: ");
        exam2 = keyboard.nextInt();
        System.out.print("Enter exam score #3: ");
        exam3 = keyboard.nextInt();

        avg = (exam1 + exam2 + exam3) / 3.0;   //figure out average, make sure to generate a double

        if (avg >= 90) {
            grade = 'A';
        } else if (avg >= 80) {
            grade = 'B';
        } else if (avg >= 70) {
            grade = 'C';
        } else if (avg >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }   //Create Multibrach if-else if based on scores that sets appropriate letter grade (char) for each branch

        ////console output
        System.out.printf("Average = %.1f%nLetter Grade = %c%n", avg, grade);   //Use printf along with %c and %.1f placeholders

    }////end main
}////end class

