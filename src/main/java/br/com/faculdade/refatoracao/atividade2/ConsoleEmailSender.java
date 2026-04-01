package br.com.faculdade.refatoracao.atividade2;

public class ConsoleEmailSender implements EmailSender {
    @Override
    public void send(String email, String content) {
        System.out.println("Enviando email para: " + email);
        System.out.println("Conteúdo:");
        System.out.println(content);
    }
}
