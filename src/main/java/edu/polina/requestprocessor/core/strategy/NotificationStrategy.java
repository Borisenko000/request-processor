package edu.polina.requestprocessor.core.strategy;

import edu.polina.requestprocessor.api.request.RequestBodyDTO;
import edu.polina.requestprocessor.core.model.entity.NotificationOutbox;
import edu.polina.requestprocessor.core.model.enums.Type;

public interface NotificationStrategy {

    public NotificationOutbox prepareNotification(RequestBodyDTO requestBodyDTO);

    public Type getType();

}
