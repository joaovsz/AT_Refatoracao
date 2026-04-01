package br.com.faculdade.refatoracao.atividade1;
public class ScoreClassifier {
    public static final int RARE_CASE_VALUE = -9999;
    public Classification classify(int score) {
        if (isRareCase(score)) {
            return Classification.RARE_CASE;
        }
        if (isHigh(score)) {
            return Classification.HIGH;
        }
        if (isMedium(score)) {
            return Classification.MEDIUM;
        }
        return Classification.LOW;
    }
    private boolean isRareCase(int score) {
        return score == RARE_CASE_VALUE;
    }
    private boolean isHigh(int score) {
        return score > 10;
    }
    private boolean isMedium(int score) {
        return score == 10;
    }
}
