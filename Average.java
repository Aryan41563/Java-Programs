package com.Aryan;
import java.util.*;
public class Average {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double sum = 0;
        double avg = 0;
        while (true) {
            System.out.println("Enter the number");
            double n = sc.nextDouble();
            if (n == 0) {
                break;
            }
            sum = sum + n;
            avg = sum / n;
        }
        System.out.println("Average is " + avg);
    }
}
