package br.com.faculdade.refatoracao.atividade2;

public enum InvoiceType {
    SIMPLE("Nota fiscal simples", "Simples"),
    TAXED("Nota fiscal com imposto", "Com imposto"),
    UNKNOWN("Tipo desconhecido", "Desconhecido");

    private final String processingMessage;
    private final String printableLabel;

    InvoiceType(String processingMessage, String printableLabel) {
        this.processingMessage = processingMessage;
        this.printableLabel = printableLabel;
    }

    public String processingMessage() {
        return processingMessage;
    }

    public String printableLabel() {
        return printableLabel;
    }

    public static InvoiceType fromCode(int code) {
        return switch (code) {
            case 1 -> SIMPLE;
            case 2 -> TAXED;
            default -> UNKNOWN;
        };
    }
}
