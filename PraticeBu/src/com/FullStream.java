package com;
import java.util.*;

public class FullStream {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(5, 10, 15, 20);

        list.stream()
            .filter(n -> n > 10)   // intermediate
            .map(n -> n * 2)       // intermediate
            .forEach(System.out::println); // terminal
    }
}