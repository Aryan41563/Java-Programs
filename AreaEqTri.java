package com.Aryan;
import java.util.*;
public class AreaEqTri {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side of triangle");
        double  a = sc.nextDouble();
        double Ar =(((1.732)/4)*a*a);
        System.out.println("Area of Equilateral Triangle is="+Ar);
    }
}
