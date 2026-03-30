package edu.polina.requestprocessor.api.controller;

import edu.polina.requestprocessor.api.request.RequestBodyDTO;
import edu.polina.requestprocessor.api.response.ResponseDTO;
import edu.polina.requestprocessor.core.service.impl.OutboxServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RequestControllerImpl implements edu.polina.requestprocessor.api.controller.impl.RequestController {

    private final OutboxServiceImpl notificationOutboxSerivce;

    @Override
    public ResponseEntity<ResponseDTO> sendNotification(@RequestBody RequestBodyDTO requestBodyDTO) {
        ResponseDTO responseDTO = notificationOutboxSerivce.sendNotification(requestBodyDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}
