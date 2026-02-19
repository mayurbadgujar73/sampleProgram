package SamplePrograms.Java11Features;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileApiDemo {

    public static void main(String[] args) throws IOException {

        Path filePath = Paths.get("D:/abc.txt");
        String fileContent = Files.readString(filePath, StandardCharsets.UTF_8); //readString
        System.out.println(fileContent);

        Path filePath1 = Paths.get("D:/abc1.txt");
        String content = "Hiiiiiiiii";
        Files.writeString(filePath1,content,StandardCharsets.UTF_8); //writeString
    }
}
// Java 11 has introduced some new methods in File class(readString,writeString) and these methods provide better handling with file.
