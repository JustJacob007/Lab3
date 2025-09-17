import java.util.Scanner;
/**
 * The user enters in three numbers and the program outputs them from smallest to largest.
 * 
 * @author Jacob Gerbasi, jgerbasi@student.sdccu.edu
 * @version v1.0
 * @since 9/15/2025
 */

public class Sorting{
    public static void main (String[] args){
        int n1, n2, n3;
        int low, med, high;//int vars for each number (ie n1) and ints for low, med, high
        
        Scanner keyboard = new Scanner(System.in);//Create a Scanner object
        System.out.print("Enter the number 1: ");
        n1 = keyboard.nextInt();
        System.out.print("Enter the number 2: ");
        n2 = keyboard.nextInt();
        System.out.print("Enter the number 3: ");
        n3 = keyboard.nextInt();//create an input message and use Scanner object collect 3 numbers to be sorted

        ////Look for when n1 is smallest section
        if ((n1<=n2) && (n1<=n3)){ 
            low = n1;
            if(n2 <= n3){
                med = n2;
                high = n3;
            }
            else{
                high = n2;
                med = n3;
            }
            //figure out if n2 is smaller or equal to n3, 
                //if true n2 is ?, n3 is ?
                //else n2 is ?, n3 is ?
        }
        
        ////Above n1 is smallest, now we need to figure out when n2 is smallest section
        else if (n2<=n3) { //n2 is smallest
            low = n2;
                if(n1<=n3){
                    med = n1;
                    high = n3;
                }
                    else{
                       med = n3;
                       high = n1;
                    }            //figure out if n1 is smaller or equal to n3, 
                //if true n1 is ?, n3 is ?
                //else n1 is ?, n3 is ?
        }
        
        ////Above are n1 and n2 smallest sections.  Therefore, by default (else) only n3 is left to be the smallest
        else { ////n3 is smallest
            low = n3;
            if(n1 <= n2){
                med = n1;
                high = n2;
            }
            else{
                med = n2;
                high = n1;
            }
            //figure out if n1 is smaller or equal to n2, 
                //if true n1 is ?, n2 is ?
                //else n1 is ?, n2 is ?
        }
        System.out.println("The inputs sorted smallest to largest are: " + low + ", " + med + ", " + high);
        //Message that says - The inputs sorted smallest to largest are: <low> <med> <high>
    }////end main
}////end class
