//Basic Java Program to check whether a number is positive, negative or zero.
//date: 2026-12-28
//day: 01

import java.util.*;
public class PositiveNegitiveZero {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number :");
      try{
        int num=sc.nextInt();
        if(num < 0){
            System.out.println("Number is Negative");
        }
        else if(num > 0)
        {
            System.out.println("Number is Positive");
        }
        else{
            System.out.println("Number is Zero");
        }
    }
     catch(InputMismatchException  e){
        System.out.println("Please enter a number instead of a string.");
     }
    }
}
