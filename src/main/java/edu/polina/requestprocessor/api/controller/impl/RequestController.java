package edu.polina.requestprocessor.api.controller.impl;

import edu.polina.requestprocessor.api.constants.ApiConstants;
import edu.polina.requestprocessor.api.request.RequestBodyDTO;
import edu.polina.requestprocessor.api.response.ResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping(ApiConstants.REQUEST_CONTROLLER)
public interface RequestController {

    @PostMapping
    public ResponseEntity<ResponseDTO> sendNotification(@RequestBody RequestBodyDTO requestBodyDTO);
}
