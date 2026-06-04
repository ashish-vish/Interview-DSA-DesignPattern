package stream;

import java.util.Arrays;
import java.util.List;

public class StringContainingA {
    static void main() {
        List<String> strings = Arrays.asList("toy","apple", "banana", "orange", "grape","shdcndn");
        char c = 'a';
        List<String> list = strings.stream()
                .filter(s -> s.contains(String.valueOf('a')))
                .toList();
        System.out.println(list);
    }
}
