package br.com.faculdade.refatoracao.atividade2;

public class InvoiceEmailValidator {
    public boolean isValid(String email) {
        return email != null && email.contains("@");
    }
}
