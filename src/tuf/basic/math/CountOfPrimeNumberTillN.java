package tuf.basic.math;

public class CountOfPrimeNumberTillN {
    static void main() {
        System.out.println(isPrime(5));
    }

    static boolean isPrime(int n){
        int sqrt = (int)Math.sqrt(n);
        for (int i=2; i<=sqrt; i++){
            if (n%i==0)
                return false;
        }
        return true;
    }
}
