package tuf.basic.string;

import java.util.Arrays;

public class LongestCommonPrefix {
    static void main() {
        String[] str = {"flowers" , "flow" , "fly", "flight" };
        int len = str.length;
        Arrays.sort(str);
        String fs = str[0];
        String ls = str[len-1];

        int flen = fs.length();
        int llen = fs.length();

        int index =0 ;
        StringBuilder sb = new StringBuilder();
        while(index < flen && index < llen){
            if(fs.charAt(index) == ls.charAt(index))
                sb.append(fs.charAt(index));
            else
                break;
            index++;
        }
        System.out.println(new String(sb));
    }
}
