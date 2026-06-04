package practice;

public class CommonRepeatedCharacter {
    static void main() {
        String[] strs = {"flower","flow","flight"};
        String first = strs[0];
        String last = strs[strs.length-1];
        int minLength = Math.min(first.length(), last.length());
        int count =0;
        for (int i=0;i<minLength;i++){
            if (first.charAt(i)==last.charAt(i))
                count++;
            else{
                break;
            }
        }
        String result = first.substring(0, count);
        System.out.println(result);
    }
}
