
/**
 * Write a description of class questio1_wek4_W here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class questio1_wek4_W
{   public static void main(String[] args){
        Scanner in =new Scanner(System.in);
        System.out.println("Enter the marks obtained :");
        double marks=in.nextDouble();
        double passmark=40.0;//threshold marks
        if (marks>=passmark){
            System.out.println("The student has passed");
        }
        else{
            System.out.println("The student has failed");
        }









}
}