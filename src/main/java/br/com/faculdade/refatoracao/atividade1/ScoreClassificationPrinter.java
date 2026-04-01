package br.com.faculdade.refatoracao.atividade1;

import java.io.PrintStream;

public class ScoreClassificationPrinter {
    private final ScoreClassifier classifier;
    private final PrintStream output;

    public ScoreClassificationPrinter(ScoreClassifier classifier, PrintStream output) {
        this.classifier = classifier;
        this.output = output;
    }

    public void printClassification(int score) {
        Classification classification = classifier.classify(score);
        output.println(classification.label());
    }
}
