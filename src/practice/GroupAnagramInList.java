package practice;

import java.util.*;

public class GroupAnagramInList {
    static void main() {
        String[] strs =  {"eat","tea","tan","ate","nat","bat"};
        Map<String, List<String>> anagramListMap= new HashMap<>();
        for (String str : strs){
            String anagramOf = isAnagramOf(str);
            anagramListMap.putIfAbsent(anagramOf,new ArrayList<>());
            anagramListMap.get(anagramOf).add(str);
        }
        System.out.println(anagramListMap);
    }

    static String isAnagramOf(String str){
        char[] charArray = str.toCharArray();
        Arrays.sort(charArray);
        return new String(charArray);
    }
}
