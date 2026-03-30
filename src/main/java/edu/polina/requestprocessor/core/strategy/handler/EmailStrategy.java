package edu.polina.requestprocessor.core.strategy.handler;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import edu.polina.requestprocessor.api.request.RequestBodyDTO;
import edu.polina.requestprocessor.core.model.entity.NotificationOutbox;
import edu.polina.requestprocessor.core.model.enums.Type;
import edu.polina.requestprocessor.core.repository.NotificationOutboxRepository;
import edu.polina.requestprocessor.core.strategy.NotificationStrategy;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Component
public class EmailStrategy implements NotificationStrategy {

    private final NotificationOutboxRepository notificationOutboxRepository;

    private final ObjectMapper objectMapper;

    private static final String TOPIC = "email-events";

    @Override
    @SneakyThrows
    @Transactional
    public NotificationOutbox prepareNotification(RequestBodyDTO requestBodyDTO)  {
        UUID uuid = UUID.randomUUID();
        try {
            String payload = objectMapper.writeValueAsString(requestBodyDTO);

            NotificationOutbox notificationOutbox = NotificationOutbox.builder()
                    .topic(TOPIC)
                    .key(uuid.toString())
                    .value(payload)
                    .sent(false)
                    .build();

            NotificationOutbox saved = notificationOutboxRepository.save(notificationOutbox);

            log.info("Подготовлено сообщение для отправки. Key: {}, Payload: {}, topic: {}",
                    uuid,
                    payload,
                    TOPIC);
            return saved;
        } catch (JsonProcessingException e) {
            log.error("Ошибка десериализации", e);
            throw new RuntimeException(e.getMessage(), e.getCause());
        }
    }

    @Override
    public Type getType() {
        return Type.EMAIL;
    }
}
