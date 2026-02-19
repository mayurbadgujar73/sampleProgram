package SamplePrograms;

import java.util.Hashtable;

public class HashtableEx {
    public static void main(String[] args) {
        Hashtable<String, String> table = new Hashtable<>();

        table.put("1",null);

        System.out.println(table.get("2"));
    }
}
