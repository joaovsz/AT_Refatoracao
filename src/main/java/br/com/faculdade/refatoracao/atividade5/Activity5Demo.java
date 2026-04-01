package br.com.faculdade.refatoracao.atividade5;

public class Activity5Demo {
    public static void main(String[] args) {
        NotificationService notificationService = new NotificationService();
        notificationService.notifyUser("EMAIL", "Seu pedido foi enviado.");
        notificationService.notifyUser("SMS", "Seu código de verificação é 1234.");
        notificationService.notifyUser("PUSH", "Você recebeu um novo alerta.");
    }
}
