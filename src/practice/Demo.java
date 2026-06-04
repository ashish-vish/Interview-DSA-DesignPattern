package practice;

import java.util.Arrays;

public class Demo {
    static void main() {
        String[] strs = {"flower","flow","flight"};
        Arrays.sort(strs);
        for (String str : strs)
            System.out.print(str+", ");
//        System.out.println(strs[strs.length-1]);
        String first = strs[0];
        String last = strs[strs.length-1];
        int minLength = Math.min(first.length(), last.length());
        System.out.println();
        String result ="";
        char[] ch = new char[minLength];
        int count =0;
        for (int i=0;i<minLength;i++){
            if (first.charAt(i)==last.charAt(i))
                ch[count++]=first.charAt(i);
            else{
                System.out.println(ch);
                return;
            }

        }

    }
}
