package tuf.basic.math;

public class LCM {
    static void main() {
        int n1 = 3;
        int n2 = 5;
        int lcm = (n1 * n2) / gcd(n1,n2);
        System.out.println(lcm);
    }
    private static int gcd (int a,int b){
        while(b !=0 ){
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
