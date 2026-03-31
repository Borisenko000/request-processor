package edu.polina.requestprocessor.api.controller;

import edu.polina.requestprocessor.api.request.RequestBodyDTO;
import edu.polina.requestprocessor.api.response.ResponseDTO;
import edu.polina.requestprocessor.core.service.OutboxService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RequestControllerImpl implements edu.polina.requestprocessor.api.controller.impl.RequestController {

    private final OutboxService outboxService;

    @Override
    public ResponseEntity<ResponseDTO> sendNotification(@RequestBody RequestBodyDTO requestBodyDTO) {
        ResponseDTO responseDTO = outboxService.sendNotification(requestBodyDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}
