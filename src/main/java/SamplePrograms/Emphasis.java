package SamplePrograms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Emphasis {
    public static void main(String[] args) {
        List<Integer> intArr = new ArrayList<>();

        intArr.add(2);
        intArr.add(5);
        intArr.add(5);
        intArr.add(9);
        intArr.add(2);

        List<Integer> i = intArr.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(s -> s.getValue() > 1)
                .map(Map.Entry::getKey).collect(Collectors.toList());
        System.out.println(i);

        ConcurrentHashMap<Integer, String> map = new ConcurrentHashMap<Integer,String>();
        map.put(1,"abc");
        map.put(2,"def");

        SingletonEx ex = SingletonEx.getInstance();
        SingletonEx ex2 = SingletonEx.getInstance();

        System.out.println(ex.hashCode());
        System.out.println(ex2.hashCode());


    }
}

class SingletonEx{

    private static SingletonEx ex;

    public SingletonEx(){}

    public static SingletonEx getInstance(){
        if (ex == null)
            ex = new SingletonEx();

        return ex;
    }


}
