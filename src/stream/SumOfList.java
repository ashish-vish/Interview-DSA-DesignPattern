package stream;

import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;

public class SumOfList {
    static void main() {
        List<Integer> list = List.of(1,2,3,4,5,6,7,8,9);
//        Integer sum = list.stream()
//                .reduce(Integer::sum)
//                .get();

        int sum = list.stream()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(sum);

        OptionalDouble avg = list.stream()
                .mapToInt(Integer::intValue)
                .average();
        System.out.println(avg.getAsDouble());

        OptionalInt max = list.stream()
                .mapToInt(x -> x.intValue())
                .max();
        System.out.println(max.getAsInt());
    }


}
