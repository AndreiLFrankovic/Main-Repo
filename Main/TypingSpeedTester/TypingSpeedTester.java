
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
                System.out.println("5");
                TimeUnit.SECONDS.sleep(1);
                System.out.println("4");
                TimeUnit.SECONDS.sleep(1);
                System.out.println("3");
                TimeUnit.SECONDS.sleep(1);
                System.out.println("2");
                TimeUnit.SECONDS.sleep(1);
                System.out.println("1");
                TimeUnit.SECONDS.sleep(1);
                System.out.println("GO!");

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
                int correctCharacters = 0;
                for (int i = 0; i < Math.min(userInputWithoutSpaces.length(), sentenceWithoutSpaces.length()); i++) 
                    {
                    
                        if (userInputWithoutSpaces.charAt(i) == sentenceWithoutSpaces.charAt(i)) {
                        correctCharacters++;
                    }
                }
                double accuracy1 = ((double) correctCharacters / sentenceWithoutSpaces.length()) * 100;
                double accuracy = Math.round(accuracy1);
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
