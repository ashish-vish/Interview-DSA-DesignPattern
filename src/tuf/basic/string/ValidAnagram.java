package tuf.basic.string;

import java.util.Arrays;

public class ValidAnagram {
    static void main() {
        String s = "anagram";
        String t = "nagaram";
        System.out.println(validAnagram(s,t));
    }
    static boolean validAnagram(String s, String t){

        char[] sArray=s.toCharArray();
        char[] tArray=t.toCharArray();

        if(sArray.length!=tArray.length)
            return false;

        Arrays.sort(sArray);
        Arrays.sort(tArray);

        for(int i=0;i<sArray.length;i++){
            if(sArray[i]!=tArray[i])
                return false;
        }
        return true;
    }
}
