import java.util.Scanner;
/**
 * The user enters in a number 1-3 and the program displays that number in roman numerals.
 * 
 * @author Jacob Gerbasi, jgerbasi@student.sdccu.edu
 * @version v1.0
 * @since 9/15/2025
 */
public class ProbChall_1{
    public static void main (String[] args){
        int input;
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter a number 1-3: ");
        input = keyboard.nextInt();
        
        switch(input){
            case 1:
                System.out.println("1 converted to roman numeral is I");
                break;
            case 2:
                System.out.println("2 converted to roman numeral is II");
                break;
            case 3:
                System.out.println("3 converted to roman numeral is III");
                break;
            default:
                System.out.println("The number you entered is not valid");
        }
    }
}
