package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
//        class myGreeting implements Greeting {
//            @Override
//            public void greet() {
//                System.out.println("Happy mrng");
//            }
//        }
//        Greeting g = new myGreeting( );
//        g.greet();
        Greeting gm = new Greeting() {
            @Override
            public void greet() {
                System.out.println("Happy mrng");
            }
        };
        gm.greet();

//        Greeting gm = () -> System.out.println("Happy mrng");
//        gm.greet();
    }
}