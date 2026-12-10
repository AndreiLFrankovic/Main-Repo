// Andrei Frankovic
//
// Hangman

//What is it
// This progam picks a random word from words.txt and you guess it one letter
// at a time. You can play again and it keeps your wins and losses its hangman.
//How does it work?
//First we need to declare a throw becuase their could be the error that java cant find the file
//then we have 2 scanners 1 that reads the file and the the other that takes user input. 
//Then we create an ArrayList for stuff to be put into. Then the way the arraylist gets filled is that it checks to see if the file has anpother line
//if the file has more stuff then it will, keep going this means that the code instead of the while loop words.add will esentially take those words that ot keeps
//finding on the next line and so on and place then in the arraylist called words. Then we get into the actual main game with while (playTrue)
//what this does it basiclaly if playTrue is equivalent to true then it will execute the while loop paried with the replay question it gives replayability to the game.
//Then we call 2 functions and give those 2 the arguemnts of the wring county and the word and player guesses an they ecept them with their function parameters
//Then we run some logic inside of the main while loop that comtunously checks for victory/losses and if the wrong cunty which counts valid letter guesses tha arnt inor victory count go to the
//right number then th user wins/loses the game we can also assign wrongCount which i will cpme back to later as it concerns one of the functipns.
//Then we run the drawing of the hangman logic which based on how hiugh the wrong count is means how much of the hangman the game will draw and when it 
//reaches to being fully drawn then it is game over. Now we arrive at our first function which is a boolean this is becuase this fumction deals with only
//2 things did the user input a correct letter true or false which is why a boolean is used and why it needs those parameters so it isnt blind
//It goes insid eof a while loop to the entriety of the word instead of just 1 letter as you dont needf to enter the lette itr in the correct order
//It first checks if the users guess is valid by seeing if it what they entered doesnt have a length of 1 or if isnt a letter if they do ented an incorect it simplies continue
//back to the begigning and they try again. When they type in a correct guess it then checks from a list of allthe llters that you have submitted into the prgam
//and it checks if u have typed that ellrer again. If yoy have then it writes the message that you have already submitted that letter. However
//if you havnt enterdd a a repeat or a non char then it will fially take you to the last step where it will add your guess to the letter "list" for future guesses
//  Then it will be return back at its index, when I mentiond list for char its actually just a char variable.
//Finally we have the last boolean in the code what this does is it checks the users guess, the lsit of words etc
//after chekcing it will return false if not evryting eadds up emning they hat won but if it returns true
//the user has won the game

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
                    System.out.println("That letter is incorrect");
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
        if (wrongCount >= 1) 
        {
            System.out.println("  |   O");
        } 
        else
        {
            System.out.println("  |");
        }
        if (wrongCount >= 4) 
        {
            System.out.println("  |  /|\\");
        } 
        else if (wrongCount >= 3)
        {
            System.out.println("  |  /|");
        } 
        else if (wrongCount >= 2) 
        {
            System.out.println("  |   |");
        } 
        else 
        {
            System.out.println("  |");
        }
        if (wrongCount >= 6)
        {
            System.out.println("  |  / \\");
        } 
        else if (wrongCount >= 5) 
        {
            System.out.println("  |  /");
        } 
        else 
        {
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
