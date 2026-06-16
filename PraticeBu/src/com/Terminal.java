package com;
//Terminal operation produces final result and executes stream.
import java.util.*;

public class Terminal {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(5, 10, 15, 20);

        list.stream()
            .filter(n -> n > 10)
            .forEach(System.out::println);
    }
}
