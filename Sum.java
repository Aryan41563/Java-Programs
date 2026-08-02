package com.Aryan;
import java.util.*;
public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int max = 0;
        int n;
        while (true) {
            n = sc.nextInt();
            if (n == 0) {
                break;
            }
            if(n > max){
                max = n;
            }
        }
        System.out.println(max);
        sc.close();
    }
}
