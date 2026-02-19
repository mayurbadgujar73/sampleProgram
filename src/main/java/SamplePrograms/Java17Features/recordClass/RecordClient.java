package SamplePrograms.Java17Features.recordClass;

public class RecordClient {
    public static void main(String[] args) {
        System.out.println("Normal Immutable class");
        Person p =new Person("Mayur", 30);
        System.out.println("Name :"+p.getName()+" Age"+p.getAge());

        System.out.println("Record Immutable class");
        PersonRecord personRecord = new PersonRecord("Anjali", 28);
        System.out.println(personRecord);
       // System.out.println("Name :"+personRecord.name()+" Age"+personRecord.age());

    }
}
