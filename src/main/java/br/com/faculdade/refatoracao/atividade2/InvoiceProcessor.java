package br.com.faculdade.refatoracao.atividade2;

public class InvoiceProcessor {
    private final InvoiceEmailValidator emailValidator;
    private final InvoiceFormatter formatter;
    private final EmailSender emailSender;

    public InvoiceProcessor(InvoiceEmailValidator emailValidator, InvoiceFormatter formatter, EmailSender emailSender) {
        this.emailValidator = emailValidator;
        this.formatter = formatter;
        this.emailSender = emailSender;
    }

    public void process(Invoice invoice) {
        if (!emailValidator.isValid(invoice.getClientEmail())) {
            System.out.println("Email inválido. Falha no envio.");
            return;
        }

        System.out.println(invoice.getType().processingMessage());
        String formattedInvoice = formatter.format(invoice);
        System.out.println(formattedInvoice);
        emailSender.send(invoice.getClientEmail(), formattedInvoice);
    }
}
