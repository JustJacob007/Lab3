import java.util.Scanner;
/**
 * The user enters in a date (mm/dd/yyyy) and the program determines whether the date entered is valid.
 * 
 * @author Jacob Gerbasi, jgerbasi@student.sdccd.edu
 * @version v1.0
 * @since 9/15/2025
 */

public class ValidDate{
    public static void main (String[] args){
        int month, day, year;//int vars for month, day, year
        String temp, output;//String vars for temp, output

        Scanner keyboard = new Scanner(System.in);//Create a Scanner object
        keyboard.useDelimiter("/");

        output = "";//create a blank output, output = "";
        System.out.print("Enter date in mm/dd/yyyy format: ");
        month = keyboard.nextInt();  
        day = keyboard.nextInt();    
        temp = keyboard.nextLine().substring(1);  //ie, assigns "2022" to temp, if /2022 is in the buffer!
        year = Integer.parseInt(temp);

        boolean isValid = false;

        ////Create if-else if to look for when:
        ////Section 1, day is less than 1
        if (day < 1)
            System.out.print("Can never have less than 1 day in a month. ");

        ////Section 2, day is larger than 31
        else if (day > 31)
            System.out.print("Can never have more than 31 days in a month. ");

        ////Section 3, btw 1 and 31 days, can use a switch that evaluates months with intentional bleed through
        else{  
            switch(month){
                    ////Cases for all 31 day months
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    isValid = true;
                    break;

                    ////Cases for all 30 day months
                case 4:
                case 6:
                case 9:
                case 11:  //replace Y
                    if(day <= 30){
                        isValid = true;
                    } 
                    else{
                        System.out.print("Can not have 31 days for this month. ");
                    }
                    break;

                    ////This is February
                case 2: 
                    boolean isLeapYear = false;//create isLeapYear flag and set to false
                    if(year%400==0 || (year%4==0&&!(year%100==0)))  ////Carefully look at || and && combo
                        isLeapYear = true;
                    if (isLeapYear){ ////use isLeapYear flag
                        if(day <=29) //Update X
                            isValid = true;
                        else
                            System.out.print("Can not have 30 or more days in a leap year. ");
                    }
                    else{  ////non-leap year
                        if(day <=28) //Update X
                            isValid = true;
                        else
                            System.out.print("Can not have 29 or more days in a non-leap year. ");
                    }
                    break;//prevent bleed through here with ?
                    ////end case 2:

                default:
                    System.out.println("Months must be between 1 and 12. ");
            }////End of switch
        }////End of else section for multibranch if-else if

        //// Output section using isValid flag
        if (isValid) ////if isValid is true statement below will run
            System.out.println(month + "/" + day + "/" + year + " is a valid date.");//Print month/day/year is a valid date.
        else
        System.out.println(month + "/" + day + "/" + year + " is not a valid date.");
    }////end main
}////end class
