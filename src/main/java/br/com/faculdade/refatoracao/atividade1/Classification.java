package br.com.faculdade.refatoracao.atividade1;

public enum Classification {
    HIGH("ALTO"),
    MEDIUM("MÉDIO"),
    LOW("BAIXO"),
    RARE_CASE("CASO RARO");

    private final String label;

    Classification(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
