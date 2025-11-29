
/**
 * Write a description of class question3_week4_W here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class question3_week4_W
{   public static void main (String[] args){
    Scanner in = new Scanner(System.in);
    System.out.println("Enter the number :");
    int number=in.nextInt();
    if (number>0){
        System.out.println("The number is positive");
    }
    else if(number==0){
        System.out.println("The number is ZERO");
    
    }
    else{
        System.out.println("The number is negative");
    }







}
}