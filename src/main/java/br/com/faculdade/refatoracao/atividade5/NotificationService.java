package br.com.faculdade.refatoracao.atividade5;

import java.util.Locale;
import java.util.Map;
import java.util.Optional;

public class NotificationService {
    private final Map<String, NotificationChannel> channels;

    public NotificationService() {
        this.channels = Map.of(
                "EMAIL", new EmailNotificationChannel(),
                "SMS", new SmsNotificationChannel(),
                "PUSH", new PushNotificationChannel()
        );
    }

    public void notifyUser(String channel, String message) {
        NotificationChannel resolvedChannel = Optional.ofNullable(channels.get(channel.toUpperCase(Locale.ROOT)))
                .orElseThrow(() -> new IllegalArgumentException("Canal não suportado: " + channel));
        resolvedChannel.send(message);
    }
}
