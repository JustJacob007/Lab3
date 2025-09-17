import java.util.Scanner;
/**
 * The user enters score for 3 exams. The program then calculates the average and displays the letter grade.
 * 
 * @author Jacob Gerbasi, jgerbasi@student.sdccu.edu
 * @version v1.0
 * @since 9/15/2025
 */
public class ProbChall4{
    public static void main (String[] args){
        int exam1, exam2, exam3;
        double avg;
        char grade;   

        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the score for exam 1: ");
        exam1 = keyboard.nextInt();
        System.out.print("Enter the score for exam 2: ");
        exam2 = keyboard.nextInt();
        System.out.print("Enter the score for exam 3: ");
        exam3 = keyboard.nextInt();
        
        avg = (exam1 + exam2 + exam3) / 3.0;
        //figure out average, make sure you generate a double by casting with (double) or using 3.0 in denominator

        if(avg < 60){
            grade = 'F';
        }
            else if(avg < 70){
                grade = 'D';
        }
                else if(avg < 80){
                    grade = 'C';
        }
                    else if(avg < 90){
                        grade = 'B';
        }
                        else
                            grade = 'A';
        
                            
        System.out.printf("With an avg score of %.1f" + "\nYour grade is: %c\n", avg, grade);
            
        //Create Multibrach if-else if based on scores that sets appropriate letter grade (char) for each branch

        ////console output
        //Use printf along with %c and %.1f placeholders so that average is 1 decimal place and letter grade is on next line    
            
    }////end main
}////end class
