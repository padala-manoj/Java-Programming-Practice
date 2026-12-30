//java program to find factorial of a number
//date: 2026-12-30
//day : 02
//time: 6:39PM
import java.util.*;
public class Factorial {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number :");
        while(sc.hasNextInt()){
            int num=sc.nextInt();
            int fact=1;
            for(int i=1;i<=num;i++){
                 fact=fact*i;
            }
         System.out.println("Factorial of "+num+"is :"+fact);
    }
}
}
