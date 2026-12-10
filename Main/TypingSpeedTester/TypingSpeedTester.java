
package TypingSpeedTester;
//Andrei Frankovic 

//Typing Speed Tester(TPT)

//Project Oveview

//This program is a TPT game. It has
//score check, games, and quitting. The menu
//has all of these options, ANSCI is used for colored printing of
// the countdown.

// How it Works
// So first it starts 3 variables a scanner, an arraylust and a string array. Then these are sent to Menu via the arguments of
//Menu(words, scanner, scores); and its accepted through their parameters of words, Scanner scanner, ArrayList<String> scores)
//Ther eks also a throws exception which basically says that their might be a problem and if their is its x in this case it is for
// //thrown when a thread is sleeping etc. then we define our colors for the ANSCI art and place the code in a while true loop so that it has
// replayabaility then the user choices and option the game begins and it does a countdown which utilizes pauses and then it doesn this String sentence = "";
        // String sentence = "";        
//for (int i = 0; i < 15; i++) {
              //      String randomWord = words[random.nextInt(words.length)];
             //       System.out.print(randomWord + " ");
              //      sentence += randomWord + " ";
              //  }
              //  System.out.println();
//What this does is it choices 15 words, so what it does is it looks at how long the array is which is something from 0 to 1 less than what words.lenght
//is and then it will print that choice out with a space in front of it and then it adds it to the sentence witha s apce in front of it. 
//then the code continues does some timing stuff and then it does this int wpm = (int) ((((double) numberOfWords / 5) / timeElapsedConverter) * 60); 
//what this does it that it is a double meaning it can hold decimals for a more preicise soltuom and then its divied by 5 then its
//divieed by the other numbe then timed 60 and then the extra decomila are dropped as it converts to an integer. then it replaces all the spaces
// via ReplaceAll and //s which gets rid of all "" aka spaces in the sentence rpovided and the user answer and sends those down to a thing ill talk abojut later. Then
//we have some more cool math  double accuracy1 = (1.0 - (double) mistakes / sentenceWithoutSpaces.length()) * 100; basically what this 
//does is that it grabs the mistkaes from that thing that we sent the variables down to early and it divieds by the sentxe without spaces length and then times it by
//100 and now that this does it badically the 1.0/1.0 funcctuons as 100% and the .0 is for the decimals. bascially i,agine that the user made 2 mistakes and 
//the length is 10 what that does it 1.0-(2/10) and that gives 0.8 then times 100 gives 80% accuracy.    double accuracy = Math.max(0, Math.round(accuracy1));
// then we take that accuracy count and round it and the code deiced between the rounded number(while number)
// and 0 so it w\ill nevr be - so that it isnt a weird number now we get down to countMistakes which is basically one giant while
//loop ok so we first make the variables for the loop 0 before this happens we send it the argument of both of the preivous space cleared variables
//if i ands j matches then the while loops moves on it checks voa charat(i) == charat(j) and if they are equal
// it moves on to the next char in the sentence and compares them. If it does see a mistke then it adds to mistake. and advances
//Now it comes to the logic of this thing. For the first chance it sees if your char matches the next char in the sruwnce and it assumes
//that the user missed a char in their input and skips it by advaning i. then that that doesnt work it checks if the current expetec char matches
//the next typed char and it ssumes u typed it extra and advanced j. If they dont amtch its just a akitsmatch and adance s both of them
//then return the msitkaes found and the chars lef tober at the end of the string. Lets say that it wanted cat
// and the user typed ct and A and t the next one it wants is t which matches the t so that it advances just i to skip that A 
// it doesn soethign simalr for cat typed as caat wjich match the expect t at the extra a so the next typed char should be t so it advance j to skip
///the extra a then the return will do some more math basically if it exoect cat and the user tpes ca then the loop stops becuasde expect.length( )-1 
/// // is for the t thats gone. and the other one is 0 as it returns 1 mistake. then it rpitns wevrything out and adds to thr scote
/// how this worls is that it chwcks if the lost contains stuff and if it jhas tuff then ti gor thriga for loop and put the curent score
/// in the score variable and its printed.

import java.util.concurrent.TimeUnit;
import java.util.Scanner;
import java.util.Random;
import java.time.LocalTime;
import java.util.ArrayList;

public class TypingSpeedTester {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> scores = new ArrayList<>();
        String words[] = {
                "Envelope", "Hare", "Pineapple", "Giraffe", "Computer",
                "Keyboard", "Mouse", "Monitor", "Programming", "Java",
                "Python", "C++", "JavaScript", "HTML", "CSS", "Database",
                "Algorithm", "Function", "Variable", "Loop", "Array", "String",
                "Integer", "Boolean", "Object", "Fruit", "Vegetable", "Animal", "Bird", "Fish", "Reptile",
                "Mammal", "Insect", "Flower", "Tree", "Mountain", "River", "Ocean", "Desert", "Forest", "Rain",
                "Snow", "Sunshine", "Thunderstorm", "Lightning", "Rainbow",
                "Car", "Bicycle", "Motorcycle", "Bus", "Train", "Airplane", "Boat",
                "Ship", "Submarine", "Rocket", "Satellite", "Planet", "Star", "Galaxy", "Universe",
                "Music", "Song", "Melody", "Harmony", "Rhythm"
        };
        Menu(words, scanner, scores);

    }
    public static final String ansi_Reset = "\u001B[0m";
    public static final String ansi_Red = "\u001B[31m";
    public static final String ansi_Green = "\u001B[32m";
    public static final String ansi_Yellow = "\u001B[33m";
    public static void Menu(String[] words, Scanner scanner, ArrayList<String> scores) throws InterruptedException {
        
        while (true) {
             
            System.out.println("Welcome to the Typing Speed Tester!");
            System.out.println("Please select an option:");
            System.out.println("1. Start Typing Test");
            System.out.println("2. View Scores");
            System.out.println("3. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.println(
                        "After the countdown ends. Please type the following sentence as quickly and accurately as possible:");
                
                System.out.println(ansi_Green + "5" + ansi_Reset);
                TimeUnit.SECONDS.sleep(1);
                System.out.println(ansi_Green+ "4"+ ansi_Reset);
                TimeUnit.SECONDS.sleep(1);
                System.out.println(ansi_Yellow+"3"+ansi_Reset);
                TimeUnit.SECONDS.sleep(1);
                System.out.println(ansi_Yellow+"2"+ansi_Reset);
                TimeUnit.SECONDS.sleep(1);
                System.out.println(ansi_Red+"1"+ansi_Reset);
                TimeUnit.SECONDS.sleep(1);
                System.out.println(ansi_Red+ "GO!"+ansi_Reset);

                Random random = new Random();
                
                String sentence = "";
                for (int i = 0; i < 15; i++) {
                    String randomWord = words[random.nextInt(words.length)];
                    System.out.print(randomWord + " ");
                    sentence += randomWord + " ";
                }
                System.out.println();

                double stopwatch = LocalTime.now().toNanoOfDay();
                
                String userInput = scanner.nextLine();
                
                double stopwatchEnd = LocalTime.now().toNanoOfDay();
                

                double timeElapsed = stopwatchEnd - stopwatch;
                
                double timeElapsedConverter = timeElapsed / 1000000000;
                
                int numberOfWords = userInput.length();
                // Formula for WPM is (x characters / 5) / elapsed minutes
                int wpm = (int) ((((double) numberOfWords / 5) / timeElapsedConverter) * 60);

                String sentenceWithoutSpaces = sentence.replaceAll("\\s+", "");
                
                String userInputWithoutSpaces = userInput.replaceAll("\\s+", "");
                
                int mistakes = countMistakes(sentenceWithoutSpaces, userInputWithoutSpaces);
                
                double accuracy1 = (1.0 - (double) mistakes / sentenceWithoutSpaces.length()) * 100;
               
                double accuracy = Math.max(0, Math.round(accuracy1));
                
                System.out.println("Your accuracy is: " + accuracy + "%");
                
                System.out.println("Your typing speed is: " + wpm + " words per minute!");
                
                scores.add(wpm + " words per minute with " + accuracy + "% accuracy.");
            } else if (choice == 2) {
                ViewScores(scores);
            } else if (choice == 3) {
                System.out.println("Thank you for using the Typing Speed Tester!");
                return;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static int countMistakes(String expected, String actual) {
        int i = 0;
        int j = 0;
        int mistakes = 0;

        while (i < expected.length() && j < actual.length()) {
            if (expected.charAt(i) == actual.charAt(j)) {
                i++;
                j++;
            } else {
                mistakes++;
                if (i + 1 < expected.length() && expected.charAt(i + 1) == actual.charAt(j)) {
                    i++;
                } else if (j + 1 < actual.length() && expected.charAt(i) == actual.charAt(j + 1)) {
                    j++;
                } else {
                    i++;
                    j++;
                }
            }
        }

        return mistakes + expected.length() - i + actual.length() - j;
    }

    public static void ViewScores(ArrayList<String> scores) {
        System.out.println("Your previous scores are:");
        if (scores.isEmpty()) {
            System.out.println("No scores yet.");
        } else {
            for (String score : scores) {
                System.out.println(score);
            }
        }
    }
}
