package W10;

import java.util.Random;

class Game {
    private String playerName;
    private int score;
    private Random rand = new Random();

    public Game(String playerName) {
        this.playerName = playerName;
        score = 0;
    }

    // roll the dice (1 to 6) and add it to the score
    public int move() {
        int dice = rand.nextInt(6) + 1;
        score += dice;
        return dice;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getScore() {
        return score;
    }
}

// Tester class
public class W10L05 {
    public static void main(String[] args) {
        Game p1 = new Game("Player A");
        Game p2 = new Game("Player B");

        int round = 1;
        while (true) {
            int dice1 = p1.move();
            System.out.println("Round " + round + ": " + p1.getPlayerName() + " rolls " + dice1
                    + ", score = " + p1.getScore());
            if (p1.getScore() >= 100) {
                System.out.println(p1.getPlayerName() + " wins the game!");
                break;
            }

            int dice2 = p2.move();
            System.out.println("Round " + round + ": " + p2.getPlayerName() + " rolls " + dice2
                    + ", score = " + p2.getScore());
            if (p2.getScore() >= 100) {
                System.out.println(p2.getPlayerName() + " wins the game!");
                break;
            }
            round++;
        }
    }
}
