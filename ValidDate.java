import java.util.Scanner;
/**
 * The ValidDate program makes sure that the date that the user inputted is valid.
 * 
 * @author Janhavi Jere
 * @version v1.0
 * @since 9/21/2025
 */
public class ValidDate {
    public static void main(String[] args) {
        int month, day, year;
        String output = "";
        boolean isValid = false;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a date in mm/dd/yyyy format: ");
        String date = input.nextLine();
        String[] parts = date.split("/");
        
        month = Integer.parseInt(parts[0]);
        day = Integer.parseInt(parts[1]);
        year = Integer.parseInt(parts[2]);
                                                        

        if (day < 1) {
        output = "Can never have less than 1 day in a month.";
        } else if (day > 31) {
        output = "Can never have more than 31 days in a month.";
        } else {
            switch (month) {
                case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                isValid = true;
                break;

                case 4: case 6: case 9: case 11:
                    if (day <= 30) {
                    isValid = true;
                    } else {
                    output = "Cannot have 31 days for this month.";
                    }
                    break;

                case 2:
                    boolean isLeapYear = false;
                    if (year % 400 == 0 || (year % 4 == 0 && !(year % 100 == 0))) {
                    isLeapYear = true;
                    }

                    if (isLeapYear) {
                        if (day <= 29) {
                        isValid = true;
                        } else {
                        output = "Cannot have 30 or more days in February of a leap year.";
                        }
                    } else {
                        if (day <= 28) {
                        isValid = true;
                        } else {
                        output = "Cannot have 29 or more days in February of a non-leap year.";
                        }
                    }
                    break;

                default:
                output = "Months must be between 1 and 12.";
            }
        }

        if (isValid) {
            System.out.println(month + "/" + day + "/" + year + " is a valid date.");
        } else {
            System.out.println(month + "/" + day + "/" + year + " is not a valid date. " + output);
        }

        input.close();
    }
}
