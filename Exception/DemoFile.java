package Exception;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;

public class DemoFile {
    public static void main(String[] args) throws IOException {

        File file = new File("student.txt");
        FileWriter writer = new FileWriter("student.txt", true);
        FileReader read = new FileReader("student.txt");
        BufferedReader reader = new BufferedReader(new FileReader("student.txt"));

        if (file.createNewFile()) {
            System.out.println("file created");
        } else {
            System.out.println("File already exists");
        }
        //**Important** make sure u comment the writer part so that the same text won't get append everytime u run the code
        writer.write("116 Pareekshith\n");
        writer.write("101 rahul");
        writer.close();
        System.out.println("data written");

        int data;
        System.out.println("character reading");
        System.out.println("---------------------");
        while ((data = read.read()) != -1) {
            System.out.println((char) data);
        }
        read.close();

        String line;
        System.out.println("Line reading");
        System.out.println("----------------------");
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        reader.close();

    }
}
