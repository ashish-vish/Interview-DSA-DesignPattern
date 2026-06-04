package tuf.basic.string;

public class IsomorphicString {
    static void main() {
        String s1 = "abc";
        String s2 = "xyx";

        System.out.println(isIsomorphic(s1,s2));

    }

    static boolean isIsomorphic(String s1, String s2){
        int l1 = s1.length();
        int l2 = s2.length();

        if (l1 != l2)
            return false;

        int[] a1 = new int[256];
        int[] a2 = new int[256];

        for (int i=0;i<l1;i++){
            if(a1[s1.charAt(i)]!=a2[s2.charAt(i)])
                return false;
            a1[s1.charAt(i)]=i+1;
            a2[s2.charAt(i)]=i+1;
        }
        return true;
    }
}
