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
        Scanner scanner = new Scanner(new File("C:\\Users\\frankovica\\OneDrive - Riverview School District\\Documents\\Desktop\\Console\\Main\\Hangman\\words.txt"));
        List<String> words = new ArrayList<>();
        while (scanner.hasNext()) {
            words.add(scanner.nextLine());
        }
        scanner.close();

        Random rand = new Random();
        String word = words.get(rand.nextInt(words.size()));
        System.out.println(word);

        List<Character> playerGuesses = new ArrayList<>();
        int wrongCount = 0;
        while (true) {
            
            
            System.out.println("_______");
            System.out.println("|      |");
            if (wrongCount >= 0) {
                System.out.println("O");
            } else if (wrongCount >= 1) {
            
                System.out.println("O");
            } 
            if (wrongCount >= 2) {
                System.out.println("\\");
            } else if (wrongCount >= 3) {
                
                System.out.println("/");
            }
         }  
         if (wrongCount >= 4) {
                System.out.println(" |");
              
           
           
            }
         if (wrongCount >= 5) {
                System.out.println("/  ");
            } else if (wrongCount >= 6) {
                
                System.out.
                println("\\");
            }
            else {
                Sstem.out.println("");
            }
         }  
        
        }  
         
            
            
            
            
            
            printWordState(word, playerGuesses);
            if (!getPlayerGuess(keyboard, word, playerGuesses)) {
                wrongCount++;
            }
            if (printWordState(word, playerGuesses)) {
                
                break;
            }
         System.out.println("Please enter your guess for the word");

         if (keyboard.nextLine().equals(word)) {
            break;
         
        } 
        else {
            System.out.println("Incorrect guess. Please try again.");
        }
    }

       
    }

    private static boolean getPlayerGuess(Scanner keyboard, String word, List<Character> playerGuesses) {
       System.out.println("Enter your guess (single letter): ");
       String letterGuess = keyboard.nextLine();
       playerGuesses.add(letterGuess.charAt(0));

       printWordState(word, playerGuesses);
       return word.contains(letterGuess);
        
    }
    private static boolean printWordState(String word, List<Character> playerGuesses) {
        int correctCount = 0;
        for (int i = 0; i < word.length(); i++) {
            if (playerGuesses.contains(word.charAt(i))) {
                System.out.print(word.charAt(i));
                correctCount++;
            } else {
                System.out.print("_");
            }
        }
        System.out.println();

        return (word.length() == correctCount);
    }
}
