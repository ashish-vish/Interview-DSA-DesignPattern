package tuf.basic.string;

import java.util.*;

public class SortCharacterByFrequency {
    static void main() {
        String s = "mmmmmmmmmmnnnnnnnnnooooooooopppppppppqqqqqqqqqrrrrrrrrr";
        List<Character> cl = getCharactersAccordingToFrequencyUsingMap(s);
        System.out.println(cl);
    }

    private static List<Character> getCharactersAccordingToFrequencyUsingMap(String s) {
        Map<Character,Integer> map = new TreeMap<>();

        for (int i = 0; i< s.length(); i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        List<Map.Entry<Character, Integer>> entrySetList = new ArrayList<>(map.entrySet());
        System.out.println(entrySetList);
        entrySetList.sort((e1,e2)-> e2.getValue().compareTo(e1.getValue()));
        System.out.println(entrySetList);
        List<Character> cl = new ArrayList<>();

        for (Map.Entry<Character,Integer> entry : entrySetList){
            cl.add(entry.getKey());
        }
        return cl;
    }
}
