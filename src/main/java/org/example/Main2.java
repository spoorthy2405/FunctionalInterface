package org.example;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main2 {
    public static void main(String[] args) {
//        class MyFunction implements Function<String, Integer>
//        {
//            @Override
//            public Integer apply(String s) {
//                return s.length();
//            }
//        }
//        Function<String, Integer> f = (String s)->s.length();
//        System.out.println(f.apply("Sriinayani"));
//        class mypredicate implements Predicate<Integer> {
//
//            @Override
//            public boolean test(Integer integer) {
//                return integer%2==0;
//            }
//        }
        Predicate<Integer> p = (Integer i) -> i % 2 == 0;
        System.out.println(p.test(9));
        class consumer implements Consumer<String> {

            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        }
        Consumer<String> c =(String s)-> System.out.println(s);
        c.accept("Sriinayani");
        //UnaryOperator<Integer> u = (Integer i) -> i*i;
        //BinaryOperator<Integer> b = (Integer i1, Integer i2) -> i1+i2;

        Function<String,String> f2=String::toLowerCase;
        System.out.println(f2.apply("SRIINAYANI"));
        BinaryOperator<Integer> bb = Integer::max;
        Integer r =bb.apply(8,6);
        System.out.println(r);


        Predicate<String> pd = (String s)->s.startsWith("S");
        System.out.println(pd.test("sriinayani"));

        Consumer<Integer> cc = (Integer i)-> System.out.println(i*i);
        cc.accept(5);
    }
}
