package com.Aryan;
import java.util.*;
public class PRT {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Principle");
        int p = sc.nextInt();
        System.out.println("Enter the Rate");
        int r = sc.nextInt();
        System.out.println("Enter the time");
        int t = sc.nextInt();
        float SI = (float) (p * r * t) /100;
        System.out.println("Simple Interest="+ SI);
    }
}
