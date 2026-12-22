package W11;

import java.util.Random;

class DiceGame {
    protected static Random rand = new Random();
    private String playerName;
    protected int score;

    public DiceGame(String playerName) {
        this.playerName = playerName;
        score = 0;
    }

    public int rollDice() {
        return rand.nextInt(6) + 1;
    }

    // one turn of the game; the derived classes override this
    public void move() {
        int dice = rollDice();
        score += dice;
        System.out.println(playerName + " rolls " + dice + ", score = " + score);
    }

    public boolean isWinner() {
        return score >= 100;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getScore() {
        return score;
    }
}

class TwoDiceGame extends DiceGame {
    public TwoDiceGame(String playerName) {
        super(playerName);
    }

    @Override
    public void move() {
        int dice1, dice2;
        do {
            dice1 = rollDice();
            dice2 = rollDice();
            score += dice1 + dice2;
            System.out.print(getPlayerName() + " rolls " + dice1 + " and " + dice2 + ", score = " + score);
            if (dice1 == dice2 && !isWinner()) {
                System.out.println("  (same dice, roll again)");
            } else {
                System.out.println();
            }
        } while (dice1 == dice2 && !isWinner());
    }
}

class OneDiceGame extends DiceGame {
    public OneDiceGame(String playerName) {
        super(playerName);
    }

    @Override
    public void move() {
        int dice = rollDice();
        int turnScore = dice;
        String detail = "rolls " + dice;

        if (dice == 6) {
            int second = rollDice();
            detail += " then " + second;
            if (second == 6) {
                turnScore = 0;   // 6 twice: no score for this turn
                detail += " (6 twice, no score)";
            } else {
                turnScore += second;
            }
        }

        if (score + turnScore > 100) {
            detail += " (over 100, not counted)";
        } else {
            score += turnScore;
        }
        System.out.println(getPlayerName() + " " + detail + ", score = " + score);
    }

    @Override
    public boolean isWinner() {
        return score == 100;
    }
}

// Tester class
public class W11L04 {
    public static void play(DiceGame p1, DiceGame p2) {
        while (true) {
            p1.move();
            if (p1.isWinner()) {
                System.out.println(p1.getPlayerName() + " wins the game!");
                break;
            }
            p2.move();
            if (p2.isWinner()) {
                System.out.println(p2.getPlayerName() + " wins the game!");
                break;
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("===== Dice Game 1 (two dice) =====");
        play(new TwoDiceGame("Player A"), new TwoDiceGame("Player B"));

        System.out.println("\n===== Dice Game 2 (one dice) =====");
        play(new OneDiceGame("Player A"), new OneDiceGame("Player B"));
    }
}
