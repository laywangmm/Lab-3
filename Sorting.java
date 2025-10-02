import java.util.Scanner;
/**
 * Reads 3 integers and uses if and else statements
 *
 * @author Layipaun Wang
 * @version v1.1
 * @since 10/1/2025
 */
public class Sorting {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int n1, n2, n3;
        int min, mid, max;
        
        System.out.print("Enter 3 integers to sort: ");
        n1 = keyboard.nextInt();
        n2 = keyboard.nextInt();
        n3 = keyboard.nextInt();
        
        //hard part
        if (n1 <= n2 && n1 <= n3) {
            //n1 smallest
            min = n1;
            if (n2 <= n3) {
                mid = n2;
                max = n3;
            }
            else {
                mid = n3;
                max = n2;
            }
        }
        else if (n2 <= n1 && n2 <= n3) {
            //n2 smallest
            min = n2;
            if (n1 <= n3) {
                mid = n1;
                max = n3;
            }
            else {
                mid = n3;
                max = n1;
            }
        }
        else {
            //n3 smallest
            min = n3;
            if (n1 <= n2) {
                mid = n1;
                max = n2;
            }
            else {
                mid = n2;
                max = n1;
            }
        }
        System.out.println("Sorted: " + min + " " + mid + " " + max);
        
        keyboard.close();
            }
            }