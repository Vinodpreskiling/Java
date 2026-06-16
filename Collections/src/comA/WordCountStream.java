package comA;

import java.util.*;
import java.util.stream.*;

public class WordCountStream {
    public static void main(String[] args) {

        List<String> words = Arrays.asList(
                "java", "python", "java", "c", "python", "java"
        );

        Map<String, Long> wordCount =
                words.stream()
                     .collect(Collectors.groupingBy(
                             word -> word,
                             Collectors.counting()
                     ));

        System.out.println(wordCount);
    }
}