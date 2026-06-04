package tuf.basic.math;

import java.util.HashSet;
import java.util.Set;

/*
A perfect number is a number whose proper divisors (excluding the number itself) add up to the number itself.
 */
public class PerfectNumber {
    static void main() {
        int n = 6;
        Set<Integer> allDivisor = getAllDivisor(n);
        int sum = 0;
        for (Integer i : allDivisor){
            sum+=i;
        }
        System.out.println(sum == n);

    }
    static Set<Integer> getAllDivisor(int n){
        Set<Integer> resultSet = new HashSet<>();
        resultSet.add(1);
        int sqrt = (int) Math.sqrt(n);
        for(int i=2;i<=sqrt;i++){
            if(n%i==0){
                resultSet.add(i);
                resultSet.add(n/i);
            }
        }
        return resultSet;
    }
}
