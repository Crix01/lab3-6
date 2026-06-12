package org.example.spring_lab3_notifications.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.spring_lab3_notifications.model.enums.NotificationChannel;
import org.example.spring_lab3_notifications.model.enums.NotificationStatus;
import java.time.LocalDateTime;

public class NotificationDto {
    @NotBlank(message = "Заголовок не должен быть пустым")
    private String title;

    @NotBlank(message = "Текст сообщения не должен быть пустым")
    private String message;

    @NotNull(message = "Канал обязателен")
    private NotificationChannel channel;

    private NotificationStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime sentAt;

    @NotNull(message = "Идентификатор получателя обязателен")
    private Long recipientId;

    public NotificationDto() {}

    public NotificationDto(String title, String message, NotificationChannel channel, NotificationStatus status, LocalDateTime createdAt, LocalDateTime sentAt, Long recipientId) {
        this.title = title;
        this.message = message;
        this.channel = channel;
        this.status = status;
        this.createdAt = createdAt;
        this.sentAt = sentAt;
        this.recipientId = recipientId;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public NotificationChannel getChannel() { return channel; }
    public void setChannel(NotificationChannel channel) { this.channel = channel; }

    public NotificationStatus getStatus() { return status; }
    public void setStatus(NotificationStatus status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getSentAt() { return sentAt; }
    public void setSentAt(LocalDateTime sentAt) { this.sentAt = sentAt; }

    public Long getRecipientId() { return recipientId; }
    public void setRecipientId(Long recipientId) { this.recipientId = recipientId; }
}
