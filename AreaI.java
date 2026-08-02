package com.Aryan;
import java.util.*;
public class AreaI {
    public static void main(String[] args){
        Scanner bsc = new Scanner(System.in);
        System.out.println("Enter the base of Triangle");
        int b = bsc.nextInt();
        System.out.println("Enter the height of Triangle");
        int h = bsc.nextInt();
        int Ar = (int) ((1.5)*(b)*(h));
        System.out.println("Area of Triangle is="+Ar);
    }
}
