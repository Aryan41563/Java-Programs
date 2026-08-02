package com.Aryan;
import java.util.*;
public class AreaT {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side of Triangle");
        int side = sc.nextInt();
        int Ar = (side)*(side)*(side);
        System.out.println("Area of Triangle is="+Ar);
    }
}
