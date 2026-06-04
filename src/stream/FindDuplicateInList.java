package stream;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindDuplicateInList {
    static void main() {
        List<Integer> input = List.of(1,2,3,4,5,6,7,8,9,1,2,3);
        Set<Integer> set = new HashSet<>();
        List<Integer> output = input.stream()
                .filter(a -> !(set.add(a)))
                .toList();
        System.out.println(output);
    }
}
