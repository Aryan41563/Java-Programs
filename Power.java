package com.Aryan;
import java.util.*;
public class Power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the base");
        double a = sc.nextDouble();
        System.out.println("Enter the exponent");
        double b = sc.nextDouble();
        double pow = Math.pow(a,b);
        System.out.println("Your Power is "+pow);

    }
}
