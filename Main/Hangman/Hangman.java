package Hangman;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Hangman {
    public static void main(String[] args) throws FileNotFoundException {
       
        Scanner scanner = new Scanner(new File("C:\\Users\\frankovica\\OneDrive - Riverview School District\\Documents\\Desktop\\Console\\Main\\Hangman\\words.txt"));
        Scanner userInput = new Scanner(System.in);
        List<String> words = new ArrayList<>();
       while (scanner.hasNext()) {
            words.add(scanner.nextLine());
        }
        Random rand = new Random();
        String word = words.get(rand.nextInt(words.size()));
        List<Character> guessedLetters = new ArrayList<>();
        printWordCharacters(word, guessedLetters);
        getGuessedLettersInput(userInput, word, guessedLetters);

    }

    private static void getGuessedLettersInput(Scanner userInput, String word, List<Character> guessedLetters) {
        while (true) {
           
            System.out.println("\nPlease enter a letter: ");
            String guessedLettersInput = userInput.nextLine();
            if (guessedLettersInput.isEmpty()) {
                continue;
            }

            guessedLetters.add(guessedLettersInput.charAt(0));
            printWordCharacters(word, guessedLetters);
             
        }
    }
    private static void printWordCharacters(String word, List<Character> guessedLetters) {
        for (int i = 0; i < word.length(); i++) {
           if (guessedLetters.contains(word.charAt(i))) {
              System.out.print(word.charAt(i));
            } else {
                System.out.print("_");
            }
            System.out.print(" ");
        }
        System.out.print("\n");
    }   
}

