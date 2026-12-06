
package TypingSpeedTester;

import java.util.concurrent.TimeUnit;
import java.util.Scanner;
import java.util.Random;
import java.time.LocalTime;
public class TypingSpeedTester {
    public static void main(String[] args) throws InterruptedException {
        String words[] =
        {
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
       
        System.out.println("Welcome to the Typing Speed Tester!");
        System.out.println("After the countdown ends. Please type the following sentence as quickly and accurately as possible:");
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
        for (int i = 0; i < 15; i++) {
            String randomWord = words[random.nextInt(words.length)];
            System.out.print(randomWord + " ");
        }
        System.out.println();
        double stopwatch =LocalTime.now().toNanoOfDay();
        Scanner scanner = new Scanner(System.in);
        String userInput = scanner.nextLine();
        double stopwatchEnd = LocalTime.now().toNanoOfDay();
        double timeElapsed = stopwatchEnd - stopwatch;
        double timeElapsedConverter = timeElapsed / 1000000000;
        int numberOfWords = userInput.length();
        //Formula for WPM is (x char / 5) / 1 min = y WPM  
        int wpm = (int) ((((double) numberOfWords / 5) / timeElapsedConverter) * 60);
        System.out.println("Your typing speed is: " + wpm + " words per minute.");
    }
}
