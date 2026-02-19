package SamplePrograms.java8Features.Streams;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamDemo {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Mayur", "Anjali", "Swarup");
        Stream<String> stream = list.stream();

        //find the word that has the second-highest length
        String sentence = "I am learning streams am java java";
        String s = Arrays.stream(sentence.split(" "))
                .sorted(Comparator.comparing(String::length).reversed())
                .skip(1)
                .findFirst()
                .orElse("");
        System.out.println(s);

        //remove the duplicates from string and return the order
        String str = "dabcadefg";
        Arrays.stream(str.split("")).distinct().forEach(System.out::print);
        System.out.println("");

        //find the occurrences of each word in the given sentence
        Map<String, Long> collect = Arrays.stream(sentence.split(" "))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect);

        // Given a sentence, find the words with a specified number of vowels
        //No of vowels: 2
        String vowels = "I am learning streams API in java";
        Arrays.stream(vowels.split(" "))
                .filter(x -> x.replaceAll("[^aeiouAEIOU]", "").length() == 2)
                .forEach(System.out::print);
        System.out.println("");

        // Divide a given list of integer into even and odd numbers
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}; // this is a non-primitive array
        List<Integer> integerList = Arrays.stream(arr).boxed().toList();
        List<List<Integer>> collect1 = integerList.stream().collect(Collectors.groupingBy(x -> x % 2 == 0, Collectors.toList()))
                .entrySet().stream().map(x -> x.getValue()).collect(Collectors.toList());
        System.out.println(collect1);
        Map<Boolean, List<Integer>> collect4 = integerList.stream().collect(Collectors.partitioningBy(x -> x % 2 == 0));
        List<Integer> even = collect4.get(true);
        List<Integer> odd = collect4.get(false);
        System.out.print(even);
        System.out.print(odd);

        //given a word find the occurrences of each character
        String word = "Mississippi";
        Map<String, Long> collect2 = Arrays.stream(word.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect2);

        //arrange the numbers in ascending and descending order
        int[] num = {4, 7, 5, 6, 0, 2, 3};
        List<Integer> list1 = Arrays.stream(num).boxed().toList();
        list1.stream().sorted((a, b) -> b - a).forEach(System.out::print); // descending list
        list1.stream().sorted().forEach(System.out::println); // ascending list
        //or another way to do it
        Arrays.stream(num).mapToObj(x -> x).sorted().forEach(System.out::println); // ascending order
        Arrays.stream(num).mapToObj(x -> x).sorted(Collections.reverseOrder()).forEach(System.out::print); // descending order
        System.out.println("");

        //Given an array find the sum of unique elements
        int[] arr1 = {1, 6, 7, 8, 1, 1, 8, 8, 7};
        int sum = Arrays.stream(arr1).distinct().sum();
        System.out.println(sum);

        //given a string find the first non-repeated character
        String nonRepeated = "Hello HWorld";
        Character c1 = nonRepeated.chars().mapToObj(charss -> (char) charss).
                collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(c -> c.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst().get();
        System.out.println(c1);

        //Given a string find the first repeated character
        String repeatedChar = "HelloWorld";
        Character c = repeatedChar.chars().mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(x -> x.getValue() > 1)
                .map(Map.Entry::getKey)
                .findFirst().get();
        System.out.println(c);

        List<Integer> newInt = List.of(2, 8, 1, 3, 5, 3, 9, 7);
        newInt.stream().findFirst().ifPresent(System.out::println);
        System.out.println("......................................");
        newInt.stream().limit(3).forEach(System.out::println);
        System.out.println("......................................");
        newInt.stream().skip(2).forEach(System.out::println);
        System.out.println("......................................");
        newInt.parallelStream().forEach(System.out::print);
        System.out.println("......................................");
        newInt.parallelStream().forEachOrdered(System.out::print);
        System.out.println("......................................");
        Integer i = newInt.stream().reduce(Integer::min).get();
        System.out.println(i);
        System.out.println("......................................");
        Set<Integer> collect3 = newInt.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());
        System.out.println(collect3);

        int[] array1 = {1, 2, 3, 4, 5};
        int[] array2 = {4, 5, 3, 1, 6};

        List list2 = Arrays.asList(array1);
        List list3 = Arrays.asList(array2);

        if(list2.size()==list3.size()){
            for (Object j : list2){
                if (list3.contains(j))
                    System.out.println(true);
                else
                    System.out.println(false);
            }
        }

        System.out.println(Double.MIN_VALUE >0.0d);

        Set set = new HashSet();
        set.add(null);
        System.out.println(set.size());

        List<Integer> list4 = new ArrayList<>();
        list4.add(4);
        list4.add(5);
        list4.add(3);
        list4.add(2);

         int b = list4.stream().sorted().findFirst().get();
        System.out.println(b);

        System.out.println("//13. Write a program to convert first half of the String in lower case and second half in upper case");

        String input = "Mynameiskhan";

        int mid = input.length() / 2;
        String firstHalf = input.substring(0,mid).toLowerCase();
        String secondHalf = input.substring(mid).toUpperCase();

        String result = firstHalf+secondHalf;
        System.out.println(result);


        System.out.println(" //15. Write a java 8 program to find the words starting with vowels");
        String sentence1 = "Apple is an example of an elegant orange umbrella";
        List<String> vowelWords =
                Arrays.stream(sentence1.split("\\s+"))
                        .filter(words -> !words.isEmpty())
                        .filter(words -> words.toLowerCase().matches("^[aeiou].*"))
                        .collect(Collectors.toList());

        System.out.println(vowelWords);

        String str1 = "Swiss";
        LinkedHashMap<String, Long> collect5 = str1.chars().mapToObj(st -> (char) st).map(ss -> ss.toString().toLowerCase()).collect(Collectors.groupingBy(Function.identity(),
                LinkedHashMap::new, Collectors.counting()));

        System.out.println(collect5);

        int[] intarr = {5,4,7,3,9,2};
        OptionalInt first = Arrays.stream(intarr).sorted().distinct().findFirst();
        System.out.println(first);

        for(int k =0; k <= intarr.length-1; k++){
            if ((intarr[k] & 1) == 0)
                System.out.println("even number"+intarr[k]);
            else
                System.out.println("odd number"+intarr[k]);
        }

        String input11 = "java is java and is powerful";

        Map<String, Long> map = Arrays.stream(input11.split(" ")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(map);

    }

}

