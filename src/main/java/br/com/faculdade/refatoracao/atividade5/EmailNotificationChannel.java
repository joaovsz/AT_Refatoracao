package br.com.faculdade.refatoracao.atividade5;

public class EmailNotificationChannel implements NotificationChannel {
    @Override
    public void send(String message) {
        System.out.println("Sending EMAIL: " + message);
    }
}
