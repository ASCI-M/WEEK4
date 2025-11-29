
/**
 * Write a description of class question_11_W here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class question_11_W
{   public static void main(String[] args){
        Scanner in= new Scanner(System.in);
        System.out.println("Enter Your Income In NRP :");
        double income=in.nextDouble();
        double tax;
        if (income<=500000){
            tax=(0.01)*(income);
            System.out.println("You are being taxed RS."+ tax +" given that you earn RS."+income+" annualy");
            
        
        }
        else if( income >500000 && income <=700000){
            tax=5000 + ((0.1)*(income-500000));
            System.out.println("You are being taxed RS."+ tax +" given that you earn RS."+income+" annualy");
        
        
        
        }
        else if ( income >700000 && income <=100000){
            tax=5000 + 20000 + ((0.2)*(income-500000-200000));
            System.out.println("You are being taxed RS."+ tax +" given that you earn RS."+income+" annualy");
        }
        else if( income >1000000 && income<=2000000){
            tax= 5000 + 20000 + 60000 + ((0.3) * (income - 500000 - 200000 - 300000));
            System.out.println("You are being taxed RS."+ tax +" given that you earn RS."+income+" annualy");
        }
        else if( income>2000000 && income<=5000000){
        
            tax = 5000 + 20000 + 60000 + 300000 + ((0.36) * (income -500000 - 200000 - 300000 - 1000000));
            System.out.println("You are being taxed RS."+ tax +" given that you earn RS."+income+" annualy");
        }
        else if(income>5000000){
            tax = 5000+ 20000 + 60000 + 300000 + 1080000 + ((0.39) * (income-50000 - 200000 - 300000 - 1000000 - 3000000));
            System.out.println("You are being taxed RS."+ tax +" given that you earn RS."+income+" annualy");
        }
        else {
            System.out.println("INVALID INPUT");
        
        }

        














}
    
}