package edu.polina.requestprocessor.api.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class HttpErrorResponse {
    int httpStatus;
    Exception ex;
    String message;

}
