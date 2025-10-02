import java.util.Scanner;
/**
 * Reading 3 exam scores with scanner
 * printing the average using printf
 *
 * @author Layipaun Wang
 * @version v1.0
 * @since 09-26-2025
 */
public class ProgChall4 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        
        int exam1, exam2, exam3;
        double avg;
        char grade;
        
        System.out.print("Enter Exam 1 scores: ");
        exam1 = keyboard.nextInt();
        System.out.print("Enter Exam 2 scores: ");
        exam2 = keyboard.nextInt();
        System.out.print("Enter Exam 3 scores: ");
        exam3 = keyboard.nextInt();
        
        avg = (double)(exam1 + exam2 + exam3) / 3;
        
        if (avg >= 90) 
        grade = 'A';
        else if (avg >= 80) 
        grade = 'B';
        else if (avg >= 70) 
        grade = 'C';
        else if (avg >= 60) 
        grade = 'D';
        else grade = 'F';
        
        System.out.printf("Average: %.1f%n", avg);
        System.out.println("Letter Grade: " + grade);
        
        keyboard.close();
    }
}