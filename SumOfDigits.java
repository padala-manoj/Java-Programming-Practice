//java program to find sum of digits of a number
//date: 2026-12-28
//day: 01
//time: 12:10 PM
import java.util.*;
public class SumOfDigits {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number :");
        while(sc.hasNextInt()){
            int num=sc.nextInt();
            int sum=0;
            while(num>0){
                sum=sum+num%10;
                num=num/10;
            }
            System.out.println("Sum of digits: " + sum);
        }

    }
    
}
