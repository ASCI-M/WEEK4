
/**
 * Write a description of class question4_week4_W here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class question5_W
{   public static void main (String[] args){
    Scanner in = new Scanner(System.in);
    System.out.println("Enter the number :");
    int number=in.nextInt();
    if(number%3==0){
        if(number%5==0){
            System.out.println("The number is divisible by both 3 and 5");
        
        }
        else{
            System.out.println("The number is divisible by 3 but not by 5");
            
            
        }}
    
    else if(number%5==0){
        System.out.println("The number is divisible by 5 but not 3");
    
    
    }
    else{
         System.out.println("The number is not divisible by both 3 and 5");   
    
    }
    
}
}
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    