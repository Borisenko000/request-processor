package edu.polina.requestprocessor.core.service.impl;

import edu.polina.requestprocessor.api.request.RequestBodyDTO;
import edu.polina.requestprocessor.api.response.ResponseDTO;
import edu.polina.requestprocessor.core.model.entity.NotificationOutbox;
import edu.polina.requestprocessor.core.repository.NotificationOutboxRepository;
import edu.polina.requestprocessor.core.service.OutboxService;
import edu.polina.requestprocessor.core.service.StrategyService;
import edu.polina.requestprocessor.core.strategy.NotificationStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class OutboxServiceImpl implements OutboxService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    private final NotificationOutboxRepository repository;

    private final StrategyService strategyService;

    @Override
    @Transactional
    public ResponseDTO sendNotification(RequestBodyDTO requestBodyDTO) {
        NotificationStrategy strategy = strategyService.defineStrategy(requestBodyDTO.getType());
        NotificationOutbox saved = strategy.prepareNotification(requestBodyDTO);
        return new ResponseDTO(saved.getId());
    }

    @Override
    @Transactional
    public void attemptToSend(NotificationOutbox outbox) {
        try {
            kafkaTemplate.send(outbox.getTopic(), outbox.getKey(), outbox.getValue()).get();
            repository.updateFieldSent(outbox.getId());
            log.info("Событие отправлено. Топик: {}, сообщение: {}", outbox.getTopic(), outbox.getValue());
        } catch (Exception e) {
            repository.incrementFieldAttempt(outbox.getId());
            log.error("Ошибка обработки уведомления", e);
        }
    }
}
