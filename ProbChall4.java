import java.util.Scanner;

/**
 * ProbChall_4 asks the user to input three exam scores, and calculates the average, and assigns a letter grade.
 
 * @author Janhavi Jere
 * @version v1.0
 * @since 9/12/2025
 */
public class ProbChall4 {
    public static void main(String[] args) {
        int exam1, exam2, exam3;
        double average;
        char grade;
        
    
        Scanner input = new Scanner(System.in);
        System.out.print("Enter exam 1 score: ");
        exam1 = input.nextInt();
        
        System.out.print("Enter exam 2 score: ");
        exam2 = input.nextInt();
        
        System.out.print("Enter exam 3 score: ");
        exam3 = input.nextInt();

        average = (exam1 + exam2 + exam3) / 3.0;
        

        if (average >= 90) {
            grade = 'A';
        } else if (average >= 80) {
            grade = 'B';
        } else if (average >= 70) {
            grade = 'C';
        } else if (average >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        
   
        System.out.printf("Average: %.1f%n", average);
        System.out.printf("Letter Grade: %c%n", grade);
        
        input.close();
    }
} 
