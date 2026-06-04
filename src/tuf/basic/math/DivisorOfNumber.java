package tuf.basic.math;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class DivisorOfNumber {
    static void main() {
        int n = 17;
        Set<Integer> resultSet = new HashSet<>();
        resultSet.add(1);
        resultSet.add(n);
        int sqrt = (int) Math.sqrt(n);
        for(int i=2;i<=sqrt;i++){
            if(n%i==0){
                resultSet.add(i);
                resultSet.add(n/i);
            }
        }
        int resultCount = resultSet.size();

        int[] resultArray = new int[resultCount];
        int resultArrayIndex =0;
        for(Integer i : resultSet){
            resultArray[resultArrayIndex++]=i;
        }
        Arrays.sort(resultArray);
        System.out.println(Arrays.toString(resultArray));
    }
}
