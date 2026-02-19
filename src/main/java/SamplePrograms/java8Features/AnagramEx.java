package SamplePrograms.java8Features;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class AnagramEx {
    public static void main(String[] args) {
        String s1 = "mayura";
        String s2 = "ruyama";

        System.out.println(checkIfStringsAnagram(s1, s2));

        //find first non repeated character
        String str = "Java articles are awesome";
        Character c1 = str.chars().mapToObj(c -> (char) c).filter(c -> c != ' ')
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(k -> k.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .get();
        System.out.println(c1);

    }

    private static boolean checkIfStringsAnagram(String s1, String s2) {
        if(s1.length()!= s2.length())
            return false;
        Map<Character, Long> collect = s1.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        System.out.println(collect);
        boolean isAnagram = true;
        for (int i=0; i<s2.length();i++){
            if (!collect.containsKey(s2.charAt(i))){
                isAnagram = false;
                break;
            }
        }
        return isAnagram;
    }
}
