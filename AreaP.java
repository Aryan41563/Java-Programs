package com.Aryan;
import java.util.*;
public class AreaP {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the base of Parallelogram");
        int b = sc.nextInt();
        System.out.println("Enter the height of Parallelogram");
        int h = sc.nextInt();
        int Ar = (b*h);
        System.out.println("Area of Parallelogram is="+Ar);
    }
}
