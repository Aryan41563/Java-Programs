package com.Aryan;
import java.util.*;
public class Armstrong {
    public static void main(String[] args) {
        double count=0 , sum =0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to find an Armstrong number");
        int n = sc.nextInt();
       while(n > 0){
           n = n/10;
           count++;
        }
       while(n>0){
           int r = n%10;
           sum =  sum + Math.pow(r,count);
           n = n/10;
       }
        if(n == sum){
            System.out.println("Number is Armstrong");
        }
        else{
            System.out.println("Number is not Armstrong");
        }
    }
}
