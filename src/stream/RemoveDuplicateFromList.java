package stream;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveDuplicateFromList {
    static void main() {
        List<Integer> input = List.of(1,2,3,4,5,6,7,8,9,1,2,3);
        Set<Integer> uniqueList = new HashSet<>();
        List<Integer> collect = input.stream()
                .filter(uniqueList::add)
                .toList();
        System.out.println(collect);

    }
}
