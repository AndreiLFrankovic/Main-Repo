package Hangman;

import java.util.Random;
import java.util.Scanner;

public class Hangman {
    public static void main(String[] args) {
        Game();
    }

    public static void Game() {
        String[] words = {
            "apple",
        };
        Random random = new Random();
        int wordIndex = random.nextInt(words.length);
        String hangword = words[wordIndex];
        System.out.println("Welcome to Hangman!");
        Scanner scanner = new Scanner(System.in);
        System.out.println("What difficulty would you like to play? (Easy, Medium or Hard?)");
        String difficultyInput = scanner.nextLine();
        String difficulty = difficultyInput.trim().toLowerCase();
        int difficultySubtraction;

        switch (difficulty) {
            case "easy":
            case "easydifficulty":
            case "1":
                System.out.println("You have selected Easy difficulty.");
                difficultySubtraction = 0;
                break;
            case "medium":
            case "mediumdifficulty":
            case "2":
                System.out.println("You have selected Medium difficulty.");
                difficultySubtraction = 2;
                break;
            case "hard":
            case "harddifficulty":
            case "3":
                System.out.println("You have selected Hard difficulty.");
                difficultySubtraction = 4;
                break;
            default:
                System.out.println("Invalid difficulty selection. Please choose Easy, Medium, or Hard.");
                scanner.close();
                return;
        }

        int guessLength = hangword.length() + 3 - difficultySubtraction;
        System.out.println("You have " + guessLength + " guesses to find the word.");
        int i = 0;


        System.out.println();

        while (guessLength > 0) {
            System.out.println("You have " + guessLength + " guesses left.");
                 while (i < hangword.length()) {
            System.out.print("_ ");
            i++;
        }
        i = 0;
            System.out.println("Guess a letter in the word:\n");
       
        String guess = scanner.nextLine();

            if (guess.length() == 0) {
                System.out.println("Please enter a letter.");
                continue;
                
            }

            char guessedLetter = Character.toLowerCase(guess.charAt(0));
            boolean found = false;
            int letterIndex = 0;

            while (letterIndex < hangword.length()) {
                if (guessedLetter == hangword.charAt(letterIndex)) {
                    found = true;
                }
                letterIndex++;
            }

            if (found) {
                System.out.println("The letter you guessed is in the word.");
            } else {
                System.out.println("The letter you guessed is not in the word.");
            }
            guessLength--;
        }

        System.out.println("Game over! The word was " + hangword + ".");
        scanner.close();
    }
}