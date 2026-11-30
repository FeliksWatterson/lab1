package lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class ScoreCalculatorStatementTest {
    @Test
    void mainPrintsScoreAfterAWinAndALoss() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOutput = System.out;

        try (PrintStream capturedOutput = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(capturedOutput);
            ScoreCalculator.main(new String[0]);
        } finally {
            System.setOut(originalOutput);
        }

        assertEquals("Score: -1" + System.lineSeparator(), output.toString(StandardCharsets.UTF_8));
    }
}
