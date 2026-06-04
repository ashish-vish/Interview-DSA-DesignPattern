package stream;

import java.util.stream.Stream;

public class ReverseString {
    static void main() {
        String input = "Ashish";
        String output = Stream.of(input.split(""))
                .reduce((a, b) -> b + a)
                .get();
        System.out.println(output);
    }
}
