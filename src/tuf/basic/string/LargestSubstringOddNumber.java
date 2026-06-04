package tuf.basic.string;

public class LargestSubstringOddNumber {
    static void main() {
        String s = "000123458887888888888";
        int len = s.length();
        int evenCount=0;
        int zeroCount =0;
        for (int i=0;i<len;i++){
            if (s.charAt(i)=='0')
                zeroCount++;
            else
                break;
        }
        for (int i=len-1;i>=0;i--){
            char c = s.charAt(i);
            int num = Integer.parseInt(String.valueOf(c));
            if (num%2==0)
                evenCount++;
            else
                break;
        }
        if (len-evenCount==0){
            System.out.println("-1");
            return;
        }
        String result = s.substring(zeroCount, len - evenCount);

        System.out.println(result);

    }
}
