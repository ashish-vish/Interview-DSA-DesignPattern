package stream;

import java.util.List;

public class NUmberStartWith1 {

    static void main() {
        List<Integer> numbers = List.of(11,12221,1,2,11,123,234,12345);
        long count = numbers.stream()
                .map(num -> num + "")
                .filter(s -> s.startsWith("1"))
                .count();
        System.out.println(count);
        List<String> list = numbers.stream()
                .map(num -> num + "")
                .filter(s -> s.startsWith("1"))
                .toList();
        System.out.println(list);
    }
}
