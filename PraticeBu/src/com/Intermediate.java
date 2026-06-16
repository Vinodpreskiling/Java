package com;

//Intermediate operations are used to modify/filter data
//They do not execute immediately
import java.util.*;

public class Intermediate {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(5, 10, 15, 20);

        list.stream()
            .filter(n -> n > 10)
            .map(n -> n * 2);
    }
}
