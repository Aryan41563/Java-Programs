package com.Aryan;
import java.util.*;
public class Distance {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of x1");
        double x1 = sc.nextDouble();
        System.out.println("Enter the value of x2");
        double x2 = sc.nextDouble();
        System.out.println("Enter the value of y1");
        double y1 = sc.nextDouble();
        System.out.println("Enter the value of y2");
        double y2 = sc.nextDouble();
        double d = Math.sqrt(Math.pow(x2-x1,2)+Math.pow(y2-y1,2));
        System.out.println("Your Distance is "+d);
    }
}
