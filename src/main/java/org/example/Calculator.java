package org.example;

public class Calculator {
    public void compute(int a, int b, mathoperation mop) {
        int result = mop.operate(a, b);
        System.out.println("Result: " + result);
    }
}
