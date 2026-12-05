package Hangman;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Hangman {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner keyboard = new Scanner(System.in);
        Scanner scanner = new Scanner(new File(
                "C:\\Users\\frankovica\\OneDrive - Riverview School District\\Documents\\Desktop\\Console\\Main\\Hangman\\words.txt"));
        List<String> words = new ArrayList<>();
        while (scanner.hasNext()) {
            words.add(scanner.nextLine());
        }
        scanner.close();

        Random rand = new Random();
        int victoryCount = 0;
        int defeatCount = 0;
        boolean playAgain = true;

        while (playAgain) {
            String word = words.get(rand.nextInt(words.size())).toLowerCase();
            List<Character> playerGuesses = new ArrayList<>();
            int wrongCount = 0;

            while (true) {
                printHangedMan(wrongCount);
                printWordState(word, playerGuesses);

                if (wrongCount >= 6) {
                    defeatCount++;
                    System.out.println("You have been hanged! The word was: " + word);
                    break;
                }

                if (!getPlayerGuess(keyboard, word, playerGuesses)) {
                    wrongCount++;
                }

                if (isWordGuessed(word, playerGuesses)) {
                    victoryCount++;
                    System.out.println("You guessed the word! It was: " + word);
                    break;
                }
            }

            System.out.println("Total victories: " + victoryCount);
            System.out.println("Total defeats: " + defeatCount);
            System.out.print("Do you want to play again? (y/n): ");
            playAgain = keyboard.nextLine().trim().equalsIgnoreCase("y");
        }

        System.out.println("Thanks for playing!");
    }

    public static void printHangedMan(int wrongCount) {
        System.out.println("  +---+");
        System.out.println("  |   |");
        if (wrongCount >= 1) {
            System.out.println("  |   O");
        } else {
            System.out.println("  |");
        }
        if (wrongCount >= 4) {
            System.out.println("  |  /|\\");
        } else if (wrongCount >= 3) {
            System.out.println("  |  /|");
        } else if (wrongCount >= 2) {
            System.out.println("  |   |");
        } else {
            System.out.println("  |");
        }
        if (wrongCount >= 6) {
            System.out.println("  |  / \\");
        } else if (wrongCount >= 5) {
            System.out.println("  |  /");
        } else {
            System.out.println("  |");
        }
        System.out.println("  +-----+");
    }

    private static boolean getPlayerGuess(Scanner keyboard, String word, List<Character> playerGuesses) {
        while (true) {
            System.out.print("Enter one letter: ");
            String guess = keyboard.nextLine().trim().toLowerCase();

            if (guess.length() != 1 || !Character.isLetter(guess.charAt(0))) {
                System.out.println("That is not allowed. Please enter one letter.");
                continue;
            }

            char letter = guess.charAt(0);
            if (playerGuesses.contains(letter)) {
                System.out.println("You have already guessed that letter.");
                continue;
            }

            playerGuesses.add(letter);
            return word.indexOf(letter) >= 0;
        }
    }

    private static void printWordState(String word, List<Character> playerGuesses) {
        System.out.print("Word: ");
        for (int i = 0; i < word.length(); i++) {
            if (playerGuesses.contains(word.charAt(i))) {
                System.out.print(word.charAt(i));
            } else {
                System.out.print("_");
            }
        }
        System.out.println();
    }

    private static boolean isWordGuessed(String word, List<Character> playerGuesses) {
        for (int i = 0; i < word.length(); i++) {
            if (!playerGuesses.contains(word.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
