import java.util.Scanner;
/**
 * ProgChall1 converting roman numerals using switch
 *
 * @author Layipaun Wang
 * @version v1.0
 * @since 09-26-2025
 */
public class ProgChall1 {
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter a number between 1 and 5: ");
        int number = keyboard.nextInt();
        
        //switch 
        switch (number) {
            case 1: System.out.println(number + " in Roman numerals is I"); break;
            case 2: System.out.println(number + " in Roman numerals is II"); break;
            case 3: System.out.println(number + " in Roman numerals is III"); break;
            case 4: System.out.println(number + " in Roman numerals is IV"); break;
            case 5: System.out.println(number + " in Roman numerals is V"); break;
            default: System.out.println("Number must be between 1 and 5"); break;
        }
        keyboard.close();
        }
}
