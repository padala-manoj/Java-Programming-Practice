//java program to check whether a number is prime or not
//date: 2026-12-28
//day: 01
//time: 2:37 PM
import java.util.*;
public class PrimeNumber {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number :");
        while(sc.hasNextInt()){
         int num=sc.nextInt();
         int count=0;
         for(int i=1;i<=num;i++){
             if(num%i==0){
                 count++;
             }
         }
         if(num>=2 && count==2){
             System.out.println("Number is Prime");
         }else{
                 System.out.println("Number is not Prime");
         }
        }
    }
    }
