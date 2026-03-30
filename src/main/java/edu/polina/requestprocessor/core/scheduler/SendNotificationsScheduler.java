package edu.polina.requestprocessor.core.scheduler;

import edu.polina.requestprocessor.core.model.entity.NotificationOutbox;
import edu.polina.requestprocessor.core.repository.NotificationOutboxRepository;
import edu.polina.requestprocessor.core.service.impl.OutboxServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class SendNotificationsScheduler {

    @Value("${outbox.batch-size}")
    private int batchSize;

    private final KafkaTemplate<String, String> kafkaTemplate;

    private final NotificationOutboxRepository repository;

    private final OutboxServiceImpl outboxService;

    @Scheduled(fixedDelayString = "${outbox.delay-ms}")
    public void sendNotifications() {
        List<NotificationOutbox> events = repository.findNotificationOutbox(batchSize);
        if (!events.isEmpty()) {
            for (var event : events) {
                outboxService.attemptToSend(event);
            }
        }
    }
}
