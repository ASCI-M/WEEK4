
/**
 * Write a description of class question10_week4_W here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class question10_week4_W
{   public static void main (String[] args){
    Scanner in = new Scanner(System.in);
    System.out.println("Enter Paper Size Ranging From A0 TO A5");
    String size=in.nextLine();
    switch(size){
        case "A0"->{
            System.out.println("Your Paper Size Is " +size+ "And Dimension Is A0:  841 x 1189 mm (33.1 x 46.8 inches)");        
        
        }
        case "A1"->{
            System.out.println("Your Paper Size Is " +size+ "And Dimension Is A1: 594 x 841 mm (23.4 x 33.1 inches)");             
        }
        case "A2"->{
            System.out.println("Your Paper Size Is " +size+ "And Dimension Is A2: 420 x 594 mm (16.5 x 23.4 inches)");
        
        
        
        }
        case "A3"->{
            System.out.println("Your Paper Size Is " +size+ "And Dimension Is A3: 297 x 420 mm (11.7 x 16.5 inches)");
        
        
        
        }case "A4"->{
            System.out.println("Your Paper Size Is " +size+ "And Dimension Is A4: 210 x 297 mm (8.3 x 11.7 inches)");
        
        
        
        }case "A5"->{
            System.out.println("Your Paper Size Is " +size+ "And Dimension Is A5: 148 x 210 mm (5.8 x 8.3 inches)");
        
        
        
        }
        default->{
            System.out.println("INVALID CHOICE");
        }
        
        
  
    
    
    
    
    
    
    
    
    
    
    
    }
}}
    