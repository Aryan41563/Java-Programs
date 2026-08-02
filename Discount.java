package com.Aryan;
import java.util.*;
public class Discount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Marked Price");
        double markedprice = sc.nextDouble();
        System.out.println("Enter the Discount%");
        double discount = sc.nextDouble();
        double d = (markedprice*discount)/100;
        System.out.println("Your Discount is "+d);
    }
}
