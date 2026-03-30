package edu.polina.requestprocessor.api.request;

import edu.polina.requestprocessor.core.model.enums.Type;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RequestBodyDTO {
    Type type;
    String message;
}
