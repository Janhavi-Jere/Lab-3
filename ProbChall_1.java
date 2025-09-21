import java.util.Scanner;
/**
 * ProbChall1 asks the user to enter a number from 1 to 3 and 
 * converts it into its Roman numeral.

 * @author Janhavi Jere
 * @version v1.0
 * @since 9/21/2025
 */
public class ProbChall_1 {
    public static void main(String[] args) {
        int number;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number between 1 and 3: ");
        number = input.nextInt();
        switch (number) {
            case 1:
                System.out.println("The Roman numeral for 1 is I.");
                break;
            case 2:
                System.out.println("The Roman numeral for 2 is II.");
                break;
            case 3:
                System.out.println("The Roman numeral for 3 is III.");
                break;
            default:
                System.out.println(number + " was not a valid number. Must be between 1 and 3.");
        }
        input.close();
    }
}
