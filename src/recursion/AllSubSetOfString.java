package recursion;

public class AllSubSetOfString {
    static void main() {
        String str = "Ashish";
        generateSubset(str,0,"");
    }
    public static void generateSubset(String str, int index, String currentString){
        if (index == str.length()){
            System.out.println(currentString);
            return;
        }
        generateSubset(str,index+1,currentString);
        generateSubset(str,index+1,currentString+str.charAt(index));

    }
}
