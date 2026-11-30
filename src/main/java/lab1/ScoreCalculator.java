package lab1;

public class ScoreCalculator {
    /**
     * Scores two rounds from the two lowest bits of roundResults.
     * A set bit earns the round number, and a clear bit loses it.
     */
    public int score(int roundResults) {
        int points = 0;
        for (int round = 1; round <= 2; round++) {
            int roundBit = 1 << (round - 1);
            if ((roundResults & roundBit) != 0) {
                points += round;
            } else {
                points -= round;
            }
        }
        return points;
    }

    public static void main(String[] args) {
        ScoreCalculator calculator = new ScoreCalculator();
        int firstRoundWon = 0b01;
        System.out.println("Score: " + calculator.score(firstRoundWon));
    }
}
