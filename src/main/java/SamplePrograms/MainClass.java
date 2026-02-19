package SamplePrograms;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

final class ImmutableDemo   {

    private final String name;
    private final int regNo;
    private final Map<String, String> metadata;

    public ImmutableDemo(String name, int regNo, Map<String, String> metadata)
    {
        this.name = name;
        this.regNo = regNo;

        Map<String, String> tempMap = new HashMap<>();
        for(Map.Entry<String,String> entry : metadata.entrySet()){
            tempMap.put(entry.getKey(), entry.getValue());
        }
        this.metadata = tempMap;
    }

    public String getName(){
        return name;
    }

    public  int getRegNo(){
        return regNo;
    }

    public Map<String, String> getMetadata() {
        Map<String,String> tempMap = new HashMap<>();
        for (Map.Entry<String, String> entry : this.metadata.entrySet()){
            tempMap.put(entry.getKey(),entry.getValue());
        }
        return tempMap;
    }
}

public class MainClass{
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();
        map.put("1", "first");
        map.put("2","second");

        ImmutableDemo demo = new ImmutableDemo("Demo",101, map);

        //accessing data
        System.out.println(demo.getName());
        System.out.println(demo.getRegNo());
        System.out.println(demo.getMetadata());

        //try to modify originl map
        map.put("3","third");
        System.out.println(demo.getMetadata());

        //try to modify the map returned by getMetadata()
        demo.getMetadata().put("4","fourth");

        System.out.println(demo.getMetadata());
    }
}