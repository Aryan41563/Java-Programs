package com.Aryan;
import java.util.Scanner;
public class Loops {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // for (int num=1; num<=n; num++) {
            // System.out.println(num);
       // }
        //int num = 1;
        //while (num <= n){
            //System.out.println(num);
            //num++;
        //}
        int num = 1;
        do { // IN do while loop will always run one time
            System.out.print(num + " ");
            num++;
        } while(num<=n);
    }
}
