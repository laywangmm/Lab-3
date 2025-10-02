import java.util.Scanner;
/**
 * reas a date in mm/dd/yyyy and checks if valid
 * 
 *
 * @author Layipaun Wang
 * @version v1.0
 * @since 10/1/2025
 */
public class ValidDate {
    public static void main(String[] args)
    {
        //variables
        int month, day, year;
        boolean isValid = false;
        String output = "";
        
        Scanner keyboard = new Scanner(System.in);
        keyboard.useDelimiter("/");
        
        System.out.print("Enter date to validate in mm/dd/yyy format: ");
        
        month = keyboard.nextInt();
        day = keyboard.nextInt();
        
        String temp = keyboard.nextLine();
        year = Integer.parseInt(temp.substring(1));
        
        if (day <1) {
            output = "Cant have fewer than 1 day a month.";
        } else {
            switch (month) {
                case 1:
                    case 3:
                        case 5:
                            case 7:
                                case 8:
                                    case 10:
                                        case 12:
                                            isValid = true;
                                            break;
                case 4:
                    case 6:
                        case 9:
                            case 11:
                                if (day <= 30) {
                                    isValid = true;
                                } else {
                                    output = "Cant have 31 days in this month.";
                                }
                                break;
                //leap
                case 2:
                    boolean leap = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
                    if (leap) {
                        if (day <= 29) {
                            isValid = true;
                        } else { output = "Cant have more than 29 days in the month Febuary of a leap year.";
                        }
                    } else {
                        if (day <= 28) {
                            isValid = true;
                        } else {
                            output = "Cant have 29 or more days in a year that is not a leap year.";
                        }
                    }
                    break;
                    
                    default:
                        output = "Months must be 1 to 12.";
                    }
                }
                
                if (isValid) {
                    System.out.println(month + "/" + day + "/" + year + " is a valid date ");
                } else {
                    System.out.println(month + "/" + day + "/" + year + "is not a valid date " + output);
                }
                keyboard.close();
            }
        }