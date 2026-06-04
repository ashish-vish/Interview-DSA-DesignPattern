package tuf.basic.string;

public class RotatingString {
    static void main() {
        String  s = "abcde";
        String goal = "cdeab";
        System.out.println(rotateString(s,goal));
    }
    static boolean rotateString(String s, String goal) {
        //your code goes here
        String concatString = s+s;
        if(concatString.contains(goal) && s.length() == goal.length())
            return true;
        else
            return false;
    }
}
