package com.Aryan;
import java.util.*;
public class Bill {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double Bill;
        System.out.println("Enter the number of units");
        double units = sc.nextDouble();
        if(units>0 && units<=100){
             Bill = units * 5;
            System.out.println("Bill is="+ Bill);
        }
        else if (units>100 && units<=200){
            Bill = units * 7;
            System.out.println("Bill is="+ Bill);
        }
        else if (units>200 && units<=300){
            Bill = units * 10;
            System.out.println("Bill is="+ Bill);
        }
        else if (units > 300){
             Bill = units * 12;
             System.out.println("Bill is="+ Bill);
        }
        else {
            System.out.println("Invalid input");
        }
    }
}
