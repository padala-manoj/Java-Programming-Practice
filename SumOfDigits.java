//java program to find sum of digits of a number
//date: 2024-06-05
//day: 01
//time: 11:30 AM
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
