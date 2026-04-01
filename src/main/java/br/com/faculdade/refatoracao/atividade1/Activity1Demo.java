package br.com.faculdade.refatoracao.atividade1;

public class Activity1Demo {
    public static void main(String[] args) {
        ScoreClassificationPrinter printer = new ScoreClassificationPrinter(new ScoreClassifier(), System.out);
        printer.printClassification(11);
        printer.printClassification(10);
        printer.printClassification(2);
        printer.printClassification(ScoreClassifier.RARE_CASE_VALUE);
    }
}
