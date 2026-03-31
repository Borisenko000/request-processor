package edu.polina.requestprocessor.core.strategy.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.polina.requestprocessor.core.model.enums.Type;
import edu.polina.requestprocessor.core.repository.NotificationOutboxRepository;
import edu.polina.requestprocessor.core.strategy.NotificationStrategy;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class TelegramStrategy extends NotificationStrategy {

    public TelegramStrategy(ObjectMapper objectMapper, NotificationOutboxRepository repository) {
        super(objectMapper, repository);
    }

    @Override
    public Type getType() {
        return Type.TG_MESSAGE;
    }
}
