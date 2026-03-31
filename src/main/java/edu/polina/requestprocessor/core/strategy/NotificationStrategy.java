package edu.polina.requestprocessor.core.strategy;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import edu.polina.requestprocessor.api.request.RequestBodyDTO;
import edu.polina.requestprocessor.core.model.entity.NotificationOutbox;
import edu.polina.requestprocessor.core.model.enums.Type;
import edu.polina.requestprocessor.core.repository.NotificationOutboxRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public abstract class NotificationStrategy {

    private final ObjectMapper objectMapper;

    private final NotificationOutboxRepository repository;

    public abstract Type getType();


    public NotificationOutbox prepareNotification(RequestBodyDTO requestBodyDTO) {
        UUID uuid = UUID.randomUUID();
        try {
            String payload = objectMapper.writeValueAsString(requestBodyDTO);

            NotificationOutbox notificationOutbox = NotificationOutbox.builder()
                    .key(uuid.toString())
                    .value(payload)
                    .sent(false)
                    .topic(requestBodyDTO.getType().getTopic())
                    .build();

           return repository.save(notificationOutbox);

        } catch (JsonProcessingException e) {
            log.error("Ошибка десериализации", e);
            throw new RuntimeException();
        }
    }
}
