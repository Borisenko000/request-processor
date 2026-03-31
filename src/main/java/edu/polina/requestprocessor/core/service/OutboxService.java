package edu.polina.requestprocessor.core.service;

import edu.polina.requestprocessor.api.request.RequestBodyDTO;
import edu.polina.requestprocessor.api.response.ResponseDTO;
import edu.polina.requestprocessor.core.model.entity.NotificationOutbox;

public interface OutboxService {

    ResponseDTO sendNotification(RequestBodyDTO requestBodyDTO);

    void attemptToSend(NotificationOutbox outbox);

}
