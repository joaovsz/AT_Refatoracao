package br.com.faculdade.refatoracao.atividade1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class ScoreClassificationPrinterTest {

    @Test
    void shouldPrintHighWhenScoreIsGreaterThanTen() {
        assertPrintedClassification(11, "ALTO");
    }

    @Test
    void shouldPrintMediumWhenScoreIsExactlyTen() {
        assertPrintedClassification(10, "MÉDIO");
    }

    @Test
    void shouldPrintLowWhenScoreIsBelowTen() {
        assertPrintedClassification(3, "BAIXO");
    }

    @Test
    void shouldPrintRareCaseWhenScoreIsSentinelValue() {
        assertPrintedClassification(ScoreClassifier.RARE_CASE_VALUE, "CASO RARO");
    }

    private void assertPrintedClassification(int score, String expectedText) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream output = new PrintStream(buffer, true, StandardCharsets.UTF_8);
        ScoreClassificationPrinter printer = new ScoreClassificationPrinter(new ScoreClassifier(), output);

        printer.printClassification(score);

        String printedText = buffer.toString(StandardCharsets.UTF_8).trim();
        assertEquals(expectedText, printedText);
    }
}
