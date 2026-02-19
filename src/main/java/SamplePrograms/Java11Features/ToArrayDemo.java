package SamplePrograms.Java11Features;

import java.util.Arrays;
import java.util.List;

public class ToArrayDemo {
    public static void main(String[] args) {
        List<String> nameList = Arrays.asList("mayur", "anjali");
        String[] names = nameList.toArray(new String[nameList.size()]);
        System.out.println(names.length);
        names = nameList.toArray(String[]::new); //toArray method of collection interface.
        System.out.println(names.length);
    }
}
