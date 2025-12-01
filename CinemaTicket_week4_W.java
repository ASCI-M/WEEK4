
/**
 * Write a description of class CinemaTicket_week4_W here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class CinemaTicket_week4_W
{   public static void main(String [] args){
    Scanner in = new Scanner(System.in);
    System.out.println("Enter 1 if the person is a \"CHILD\" , \nEnter 2 if the person is an \"ADULT\" or \nEnter 3 if the person is\"SENIOR\"");
    int age=in.nextInt();
    in.nextLine();
    System.out.println("Enter the language of the movie(\"ENGLISH\" OR \"HINDI\")");
    String lang=in.nextLine();
    System.out.println("Enter whether the person is a \"STUDENT\" with his/her ID available or not (Input : EITHER \"YES\" OR \"NO\")");
    String std=in.nextLine();
    System.out.println("Enter whether it is the time of \"FESTIVAL\" or not (Input : EITHER \"YES\" OR \"NO\")");
    String fest=in.nextLine();
    double price=0.0;
    
    switch (age){
        case 1->{
            price=150;
        if ( std == "YES"){
            price= price - ((0.2)*price);
        }
        else if ( std == "NO" ){
            price=price+0.0;         
        }
        if (fest=="YES"){
            price = price - ((0.15)*price);
        
        }
    
        if(lang=="ENGLISH"){
            price=price+100;
            
            
        }
        else {
            price=price+50;
        }
        System.out.println("Your final ticket price is " +price);
        
    
    }
    case 2 ->{
        price=250;
        if ( std == "YES"){
            price= price - ((0.2)*price);
        }
        else if ( std == "NO" ){
            price=price+0.0;         
        }
        if (fest=="YES"){
            price = price - ((0.15)*price);
        
        }
        else {
            price = price+0.0;
        }
        
    
    
        if(lang=="ENGLISH"){
            price=price+100;
            
            
        }
        else {
            price=price+50;
        }
        System.out.println("Your final ticket price is " +price);
        
    
    }
    case 3->{
        price=200;
        if ( std == "YES"){
            price= price - ((0.2)*price);
        }
        else {
            price=price+0.0;         
        }
        if (fest=="YES"){
            price = price - ((0.15)*price);
        
        }
        else {
            price = price+0.0;
        }
        if(lang=="ENGLISH"){
            price=price+100;
            
            
        }
        else {
            price=price+50;
        }
        System.out.println("Your final ticket price is " +price);
        
    }
    default->{
        System.out.println("Invalid choice");
    
    }}

}}
    
    
    
    















