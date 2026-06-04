package tuf.basic.string;

public class PalindromeCheck {
    static void main() {
        String s = "a";
        System.out.println(palindromeCheck(s));
    }
    public static boolean palindromeCheck(String s) {
        //your code goes here
        int len = s.length();
        int mid = len/2;
        for(int i=0;i<=mid;i++){
            if(s.charAt(i)!=s.charAt(len-i-1))
                return false;
        }
        return true;
    }
}
