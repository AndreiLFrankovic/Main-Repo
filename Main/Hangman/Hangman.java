// Andrei Frankovic
//
// Hangman
// This progam picks a random word from words.txt and you guess it one letter
// at a time. You can play again and it keeps your wins and losses.
//
// The words file is read one line at a time. It needs to have atleast one
// word. The game picks a word and makes it lowercase so guesses match.
// Each round starts with no guesses and wrongCount at zero. Correct letters
// show up in the word, wrong letters add to the drawing. You get six wrong
// guesses before you lose. Repeated guesses and other input dont count.
//
// playAgain is a boolean, it can be true or false. True keeps the game going
// and answering y, upper or lower case, lets you start another round. The win
// and loss totals stay between rounds but the guesses start over for each word.
// getPlayerGuess returns true if the letter is in the word and false if not.
// The ! before it means not, so a false answer adds to wrongCount. isWordGuessed
// checks if all the letters were found. The || means or. Continue asks again
// and break ends the round.
//
// main starts the game, reads the words and runs rounds. args could hold
// extra info when starting the program but this game does not use it.
// printHangedMan uses wrongCount to decide what parts of the drawing to show.
// getPlayerGuess uses keyboard to read input, word is the answer and
// playerGuesses keeps track of letters you already tried. trim takes off
// spaces at the ends. toLowerCase makes the guess lowercase. It only allows
// one letter. charAt(0) gets the first character, at spot zero, after checking
// the input. Character.isLetter checks that it is a letter. It rejects repeats
// and returns true if that letter is in the word.
// printWordState gets the answer word and playerGuesses list. It shows letters
// you got and blanks for the rest.
// isWordGuessed also gets the word and playerGuesses list. It checks all the
// letters and returns true when you got them all.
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
