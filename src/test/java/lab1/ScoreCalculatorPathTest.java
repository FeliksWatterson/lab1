package lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ScoreCalculatorPathTest {
    @ParameterizedTest(name = "{0} yields {2} points")
    @CsvSource({
        "loss then loss, 0, -3",
        "win then loss, 1, -1",
        "loss then win, 2, 1",
        "win then win, 3, 3"
    })
    void scoresEveryFeasiblePath(String path, int roundResults, int expectedPoints) {
        ScoreCalculator calculator = new ScoreCalculator();

        assertEquals(expectedPoints, calculator.score(roundResults), path);
    }
}
