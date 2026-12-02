package Hangman;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Hangman {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new File("C:\\Users\\frankovica\\OneDrive - Riverview School District\\Documents\\Desktop\\Console\\Main\\Hangman\\words.txt")));
        while (scanner.hasNext()) {
            System.out.println(scanner.nextLine());
        }
    }
}

