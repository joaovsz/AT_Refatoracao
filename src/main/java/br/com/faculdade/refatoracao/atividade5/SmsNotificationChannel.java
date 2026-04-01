package br.com.faculdade.refatoracao.atividade5;

public class SmsNotificationChannel implements NotificationChannel {
    @Override
    public void send(String message) {
        System.out.println("Sending SMS: " + message);
    }
}
