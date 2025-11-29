
/**
 * Write a description of class question5_week4_W here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class question4_week4_W
{   public static void main (String[] args){
    Scanner in = new Scanner(System.in);
    System.out.println("Enter the number :");
    int number=in.nextInt();
    if(number%3==0 && number%5==0){
    
        System.out.println("The number is both 3 and 5");
    
    }
    else{
        System.out.println("The number is not divisible by both 3 and 5");
    
    }
}}
    