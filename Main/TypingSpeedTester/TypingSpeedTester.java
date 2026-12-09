
package TypingSpeedTester;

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
