package tuf.basic.string;

import java.util.List;

public class ReverseStringll {
    static void main() {
        List<Character> list = List.of('h', 'e', 'l', 'l', 'o');
        reverseString(list);
    }
    public static void reverseString(List<Character> s) {
        //your code goes here
        int size = s.size();
        int mid = size/2;

        for (int i=0; i<mid; i++){
            char temp = s.get(i);
            s.set(i,s.get(size-i-1));
            s.set(size-i-1,temp);
        }
        System.out.println(s);
    }
}
