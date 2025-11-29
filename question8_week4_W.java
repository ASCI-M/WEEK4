
/**
 * Write a description of class question8_week4_W here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class question8_week4_W
{   public static void main (String[] args){
    Scanner in = new Scanner(System.in);
    System.out.println("Enter the GPA ranging from 0.0 to 4.0:");
    double gpa=in.nextDouble();
    if(gpa<0.0 || gpa>4.0){
        System.out.println("Invalid gpa Input");
    
    }
    if (gpa>=0.0 && gpa<=0.8){
        System.out.println("Your Grade is \"E\" with gpa " +gpa);
    }
    else if (gpa>0.8 && gpa<=1.6){
        System.out.println("Your Grade is \"D\" with gpa " +gpa);
    }
    else if (gpa>1.6 && gpa<=2.0){
        System.out.println("Your Grade is \"C\" with gpa " +gpa);
    }
    else if (gpa>2.0 && gpa<=2.4){
        System.out.println("Your Grade is \"C+\" with gpa " +gpa);
    }
    else if (gpa>2.4 && gpa<=3.2){
        System.out.println("Your Grade is \"B+\" with gpa " +gpa);
    }
    else if (gpa>3.2 && gpa<=4.0){
        System.out.println("Your Grade is \"A+\" with gpa " +gpa);
    }
    
    
}}