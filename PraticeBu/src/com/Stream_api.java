package com;

//Stream is used to process collection data in a functional style.
import java.util.*;

public class Stream_api {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(10, 20, 30);

        list.stream().forEach(System.out::println);
        //foreach - immediate operations
    }
}