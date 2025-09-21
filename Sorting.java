import java.util.Scanner;

/**
 * Program Description
 * 1) Declare a, b, c, and low, med, high (int)
 * 2) Create a Scanner tied to the keyboard
 * 3) Prompt for the first non-negative integer and read it into a
 * 4) Prompt for the second non-negative integer and read it into b
 * 5) Prompt for the third non-negative integer and read it into c
 * 6) Use nested if statements to set low, med, high
 * 7) Output: The numbers in increasing order are: <low> <med> <high>
 * 8) Close the Scanner
 * 
 * @author WanhongHe
 * @version v1.0
 * @since 2025-09-20
 */
public class Sorting
{
    public static void main (String[] args){
        int a, b, c;
        int low, med, high;

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter first non-negative integer: ");
        a = keyboard.nextInt();

        System.out.print("Enter second non-negative integer: ");
        b = keyboard.nextInt();

        System.out.print("Enter third non-negative integer: ");
        c = keyboard.nextInt();

        // nested ifs to assign low, med, high
        if (a <= b) {
            if (b <= c) {
                low = a; med = b; high = c;
            } else {
                if (a <= c) {
                    low = a; med = c; high = b;
                } else {
                    low = c; med = a; high = b;
                }
            }
        } else {
            if (a <= c) {
                low = b; med = a; high = c;
            } else {
                if (b <= c) {
                    low = b; med = c; high = a;
                } else {
                    low = c; med = b; high = a;
                }
            }
        }

        System.out.println("The numbers in increasing order are: " + low + " " + med + " " + high);

    }////end main
}////end class

