package Hangman;

public class PlayerData {
    String name;
    int score;
    int wins;
    int losses;

    public PlayerData(String name) {
        this.name = name;
        this.score = 0;
        this.wins = 0;
        this.losses = 0;
    }
}