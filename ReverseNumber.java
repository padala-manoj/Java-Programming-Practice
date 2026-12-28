//java program to reverse a number
//date: 2026-12-28
//day: 01
//time: 1:50 PM
import java.util.*;
public class ReverseNumber {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number :");
      while(sc.hasNextInt()){
        int num=sc.nextInt();
        int reverse=0;
        while(num!=0){
            reverse=reverse*10+num%10;
            num=num/10;
        }
        System.out.println("Rverse of the number is :"+reverse);
      }  
    }
    
}
