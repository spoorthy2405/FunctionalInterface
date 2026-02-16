package org.example;

import java.util.Scanner;
@FunctionalInterface
interface  Stringop{
    String apply(String s);
}
public class hello {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice=sc.nextInt();
        sc.nextLine();
        String text  = sc.next();
        Stringop operation;
        switch(choice)
        {
            case 1:
                operation = s -> s.toUpperCase()+ "!!!";
                break;
            case 2:
                operation = s -> s.toLowerCase()+":(";
                break;
            case 3:
                operation = s -> new StringBuilder(s).reverse().toString();
                break;
            default:
                operation = s -> "Invalid choice";

        }
        String result = operation.apply(text);
        System.out.println(result);


    }
}