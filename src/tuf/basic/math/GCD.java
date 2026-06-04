package tuf.basic.math;

public class GCD {
    static void main() {
        int a =3;
        int b=5;
        while(b !=0 ){
            int temp = b;
            b = a % b;
            a = temp;
        }
        System.out.println(a);
    }
}
