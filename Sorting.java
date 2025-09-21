import java.util.Scanner;

/**
 * Sorting program asks the user to enter three integers and then shows them in ascending order
 * 
 * @author Janhavi Jere
 * @version v1.0
 * @since 9/21/2025
 */
public class Sorting {
    public static void main(String[] args) {
        int n1, n2, n3;
        int low, med, high;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        n1 = input.nextInt();

        System.out.print("Enter second number: ");
        n2 = input.nextInt();

        System.out.print("Enter third number: ");
        n3 = input.nextInt();

        if ((n1 <= n2) && (n1 <= n3)) {
            low = n1;
            if (n2 <= n3) {
                med = n2;
                high = n3;
            } else {
                med = n3;
                high = n2;
            }
        } else if (n2 <= n1 && n2 <= n3) {
            low = n2;
            if (n1 <= n3) {
                med = n1;
                high = n3;
            } else {
                med = n3;
                high = n1;
            }
        } else {
            low = n3;
            if (n1 <= n2) {
                med = n1;
                high = n2;
            } else {
                med = n2;
                high = n1;
            }
        }

        System.out.println("The inputs sorted smallest to largest are: " + low + " " + med + " " + high);

        input.close();
    } 
} 
