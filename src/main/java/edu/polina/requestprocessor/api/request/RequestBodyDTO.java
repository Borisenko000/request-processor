package edu.polina.requestprocessor.api.request;

import edu.polina.requestprocessor.core.model.enums.Type;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RequestBodyDTO {

    @NotNull
    Type type;

    String message;
}
