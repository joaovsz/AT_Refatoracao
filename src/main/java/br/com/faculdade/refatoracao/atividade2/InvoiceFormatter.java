package br.com.faculdade.refatoracao.atividade2;

public class InvoiceFormatter {
    public String format(Invoice invoice) {
        return "--- NOTA FISCAL ---\n"
                + "Cliente: " + invoice.getClientName() + "\n"
                + "Valor: R$ " + invoice.getAmount() + "\n"
                + "Tipo: " + invoice.getType().printableLabel() + "\n"
                + "---------------------";
    }
}
