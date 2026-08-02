package com.Aryan;
import java.util.*;
public class AreaRh {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first diagonal");
        int d1 = sc.nextInt();
        System.out.println("Enter the second diagonal");
        int d2 = sc.nextInt();
        int Ar = (d1*d2)/2;
        System.out.println("Area of Rhombus is="+Ar);

    }
}
