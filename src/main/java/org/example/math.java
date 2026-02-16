package org.example;

public class math {
    public static void main(String[] args) {
      Calculator c = new Calculator();
      c.compute(8,6, (a,b) -> a*b);
    }
}