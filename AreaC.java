package com.Aryan;
import java.util.*;
public class AreaC {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Radius");
        double r = sc.nextDouble();
        double Ar = (3.14)*r*r;
        System.out.println("Area is "+Ar);
    }
}
