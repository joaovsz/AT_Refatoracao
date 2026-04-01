package br.com.faculdade.refatoracao.atividade2;

public class Activity2Demo {
    public static void main(String[] args) {
        Invoice invoice = new Invoice("Maria", "maria@email.com", 1200.0, InvoiceType.fromCode(2));
        InvoiceProcessor processor = new InvoiceProcessor(
                new InvoiceEmailValidator(),
                new InvoiceFormatter(),
                new ConsoleEmailSender()
        );
        processor.process(invoice);
    }
}
