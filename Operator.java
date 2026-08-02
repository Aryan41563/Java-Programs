package com.Aryan;
import java.util.*;
public class Operator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of a");
        double a = sc.nextDouble();
        System.out.println("Enter the value of b");
        double b = sc.nextDouble();
        System.out.println("Enter the Operator +,-,*,/");
        char op = sc.next().charAt(0);
        if(op == '+'){
            System.out.println("Result ="+(a+b));
        }
        else if(op == '-'){
            System.out.println("Result ="+(a-b));
        }
        else if(op == '*'){
            System.out.println("Result ="+(a*b));
        }
        else if(op == '/'){
            System.out.println("Result ="+(a/b));
        }
        else{
            System.out.println("Wrong Operator");
        }
    }
}
