package stream;

import java.util.Arrays;

public class ReverseWordsOfSentence {
    static void main() {
        String input = "I love java programming";
        String output = Arrays.stream(input.split(" "))
                .reduce((a, b) -> b + " " + a)
                .get();
        System.out.println(output);
    }
}
