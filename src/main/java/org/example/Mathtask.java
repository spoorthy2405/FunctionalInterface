package org.example;


import java.util.Scanner;

public class Mathtask {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        int a = sc.nextInt();
        System.out.println("Enter second number:");
        int b = sc.nextInt();

        int choice = sc.nextInt();
        mathoperation operation=null;
        switch(choice)
        {
            case 1:
                operation = (x,y)->x+y;
                break;
            case 2:
                operation = (x,y)->x-y;
                break;
            case 3:
                operation = (x,y)->x*y;
                break;
            default:
                System.out.println("Invalid choice");
        }

        Integer result = operation.operate(a,b);
        System.out.println("Result: " + result);

    }
}
