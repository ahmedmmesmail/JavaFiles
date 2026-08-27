import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        create("java");
        write("java");
        append("java");
        read("java");
        getInfo("java");
    }

    public static void create(String fileName) {
        File myFile = new File("C:\\Users\\ahmed\\Desktop\\" + fileName);
        try {
            if (myFile.createNewFile())
                System.out.println("File created: " + myFile.getName());
            else
                System.out.println("File already exists.");

        } catch (IOException e) {
            System.out.println("An error occurred.");
            throw new RuntimeException(e);
        }
    }

    public static void write(String fileName) {
        try (FileWriter myFile = new FileWriter("C:\\Users\\ahmed\\Desktop\\" + fileName)) { // try-with-resources used to be closed automatically
            myFile.write("this is amazing");
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            throw new RuntimeException(e);
        }
    }

    public static void append(String fileName) {
        try (FileWriter myFile = new FileWriter("C:\\Users\\ahmed\\Desktop\\" + fileName, true)) {
            myFile.append("\nfor only first time");
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            throw new RuntimeException(e);
        }
    }

    public static void delete(String fileName) {
        File myFile = new File("C:\\Users\\ahmed\\Desktop\\" + fileName);
        if (myFile.delete())
            System.out.println("Deleted the file: " + myFile.getName());
        else
            System.out.println("File could not be deleted.");
    }

    public static void read(String fileName) {
        File myObj = new File("C:\\Users\\ahmed\\Desktop\\" + fileName);
        try (Scanner myFile = new Scanner(myObj)) {
            while (myFile.hasNextLine()) {
                System.out.println(myFile.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    public static void getInfo(String fileName) {
        File myObj = new File("C:\\Users\\ahmed\\Desktop\\" + fileName);
        if (myObj.exists()) {
            System.out.println("File name: " + myObj.getName());
            System.out.println("Absolute path: " + myObj.getAbsolutePath());
            System.out.println("Writeable: " + myObj.canWrite());
            System.out.println("Readable " + myObj.canRead());
            System.out.println("File size in bytes " + myObj.length());
        } else {
            System.out.println("The file does not exist.");
        }
    }
}