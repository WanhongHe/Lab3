import java.util.Scanner;

/**
 * Program Description
 * 1) Prompt for a date in the form mm/dd/yyyy and read it as a String
 * 2) Split the input on "/" and parse month, day, year as integers
 * 3) Check that month is 1-12 and day is at least 1
 * 4) Disallow day > 31 for any month
 * 5) For Apr, Jun, Sep, Nov disallow day = 31
 * 6) For Feb handle leap years: allow up to 29 days if leap, else up to 28
 * 7) Print "<m>/<d>/<y> is a valid date." or "<m>/<d>/<y> is not a valid date. <reason>"
 * 8) If the format is wrong, print "Input format error. Please enter as mm/dd/yyyy."
 * 
 * @author WanhongHe
 * @version v1.0
 * @since 2025-09-20
 */
public class ValidDate
{
    private static boolean isLeap(int year){
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static void main (String[] args){
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter a date (mm/dd/yyyy): ");
        String input = keyboard.nextLine();

        try {
            String[] parts = input.split("/");
            if (parts.length != 3) {
                System.out.println("Input format error. Please enter as mm/dd/yyyy.");
                keyboard.close();
                return;
            }

            int month = Integer.parseInt(parts[0].trim());
            int day   = Integer.parseInt(parts[1].trim());
            int year  = Integer.parseInt(parts[2].trim());
            String dateStr = month + "/" + day + "/" + year;

            if (month < 1 || month > 12) {
                System.out.println(dateStr + " is not a valid date.  Months must be 1 to 12.");
                keyboard.close();
                return;
            }
            if (day < 1) {
                System.out.println(dateStr + " is not a valid date.  Days must be at least 1.");
                keyboard.close();
                return;
            }
            if (day > 31) {
                System.out.println(dateStr + " is not a valid date.  Cannot have more than 31 days in any month.");
                keyboard.close();
                return;
            }

            switch (month) {
                case 4: case 6: case 9: case 11:
                    if (day == 31) {
                        System.out.println(dateStr + " is not a valid date.  Cannot have 31 days in this month.");
                        keyboard.close();
                        return;
                    }
                    break;
                case 2:
                    if (!isLeap(year) && day >= 29) {
                        System.out.println(dateStr + " is not a valid date.  Cannot have 29 or more days in a non-leap year.");
                        keyboard.close();
                        return;
                    }
                    if (isLeap(year) && day > 29) {
                        System.out.println(dateStr + " is not a valid date.  Cannot have more than 29 days in February in a leap year.");
                        keyboard.close();
                        return;
                    }
                    break;
                default:
                    break;
            }

            System.out.println(dateStr + " is a valid date.");
        } catch (Exception e) {
            System.out.println("Input format error. Please enter as mm/dd/yyyy.");
        }

    }////end main
}////end class

