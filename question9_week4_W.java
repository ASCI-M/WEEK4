
/**
 * Write a description of class question9_week4_W here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class question9_week4_W
{   public static void main (String[] args){
    Scanner in = new Scanner(System.in);
    System.out.println("Input GPA:");
    double gpa=in.nextDouble();
    System.out.println("Enter Attendence in Percentage:");
    double att=in.nextDouble();
    System.out.println("Enter Attitude Score Ranging From 1-10 :");
    double atti=in.nextDouble();
    if(gpa>=3.2 ){
        if(att>80.0){
            if(atti>5){
                System.out.println("CONGRATULATION!!! YOU ARE ELIGIBLE FOR THE SCHOLARSHIP");
            
            }
            else{
                System.out.println("Sorry!! You are not eligible for scholarship due to poor attitude");
            }}
        else{
            System.out.println("Sorry!! you are not eligible for scholarship due to low attendance");        
        }}
    else{
        System.out.println("Sorry!!you are not eligible for scholarship due to low gpa");
        
        
    }}
        
        }
        
    
    
    
    
    
