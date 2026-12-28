//Java Program to find the largest of three numbers
//date: 2026-12-28
//day: 01
//time: 11:30 AM
import java.util.*;
public class LargestOfThree {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter First Number :");
        int num1=sc.nextInt();
        System.out.print("Enter Second Number :");
        int num2=sc.nextInt();
        System.out.print("Enter Third Number :");
        int num3=sc.nextInt();
        int largest;
        if(num1>num2 && num1>num3){
            largest=num1;
        }
        else if(num2>num1 && num2>num3){
            largest=num2;
        }
        else{
            largest=num3;
        }
        System.out.println("Largest Number is :"+largest);
    }
    
}
