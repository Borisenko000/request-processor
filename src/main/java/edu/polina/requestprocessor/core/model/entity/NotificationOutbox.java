package edu.polina.requestprocessor.core.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Comment;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "notification_outbox")
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationOutbox {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Comment("ИД записи")
    @Column(name = "id")
    private UUID id;

    @Column(name = "created_at", nullable = false)
    @Comment("Дата и время создания записи")
    @Builder.Default
    private Instant createdAt = Instant.now();

    @Column(name = "topic", nullable = false)
    @Comment("Название топика Kafka")
    private String topic;

    @Column(name = "key", nullable = false)
    @Comment("Ключ сообщения")
    private String key;

    @Column(name = "value", nullable = false, columnDefinition = "TEXT")
    @Comment("Тело сообщения")
    private String value;

    @Column(name = "sent", nullable = false)
    @Comment(" Флаг отправки")
    private Boolean sent;

    @Column(name = "attempt", nullable = false)
    @Comment("Количество попыток отправки")
    @Builder.Default
    private Integer attempt = 1;
}
