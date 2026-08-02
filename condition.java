package com.Aryan;
import java.util.Scanner;
public class condition {
    public static void main(String[] args){
        double Salary;
        Scanner input = new Scanner(System.in);
        Salary = input.nextDouble();
        if(Salary>10000) {
            double Bonus = Salary + 2000;
            System.out.println("Salary After Bonus:"+Bonus);
        }
        else{
            System.out.println("No Bonus");
        }


    }

    
}
