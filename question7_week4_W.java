
/**
 * Write a description of class question7_week4_W here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class question7_week4_W
{   public static void main (String[] args){
    Scanner in = new Scanner(System.in);
    System.out.println("Enter the mp :");
    double mp=in.nextDouble();
    System.out.println("Enter category");
    char category=in.next().charAt(0);
    double sp;
    switch(category){
        case 'A'->{
            sp=mp-(mp*60/100);
            System.out.println("Your Selling Price is = "+sp);}
        case 'B'->{
            sp=mp-(mp*40/100);
            System.out.println("Your Selling Price is = "+sp);
        
        }
        case 'C'->{
            sp=mp-(mp*20/100);
            System.out.println("Your Selling Price is = "+sp);
        
        }case 'D'->{
            sp=mp-(mp*10/100);
            System.out.println("Your Selling Price is = "+sp);
        
        }
        default->{
            System.out.println("Invalid Input");
            
        }
        
        
            
    
    
    
    
    }
    
    
    
    
    
    
    }
    
    
}
    