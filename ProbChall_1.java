import java.util.Scanner;

/**
 * ProbChall_1 class does the following:
 * 1) Prompt the user for an integer from 1 to 3
 * 2) Convert the integer to a Roman numeral using a switch
 * 3) Print the numeral or an invalid message for out-of-range input
 *
 * @author WanhongHe
 * @version v1.0
 * @since 2025-09-20
 */
public class ProbChall_1 {
    public static void main (String[] args){
        int number;   //create an int to be used for the switch
        Scanner keyboard = new Scanner(System.in);   //Create a Scanner object tied to the keyboard
        System.out.print("Enter a number (1-3): ");   //Message to the user, what do you want them to enter
        number = keyboard.nextInt();   //Use Scanner object to assign value to int created above
        
        switch(number){
            case 1:
                System.out.println("Roman numeral: I");   //Message to user saying # converted to Roman Numeral is ?
                break;   //If you don't have this, you will bleed through to other cases
            case 2:
                System.out.println("Roman numeral: II");
                break;
            case 3:
                System.out.println("Roman numeral: III");
                break;
            ////Repeat for cases 2&3
            
            ////What can you use as a catch all if the user does not enter a number from 1->3
            default:
                System.out.println(number + " is not a valid number. Must be between 1 and 3.");   //Message to user indicating <input-what was entered> + was not not a valid number, must be btw 1->3
                break;   //Not that you need this here since you will not be able to bleed thru, but it is considered proper
        }
    }
}