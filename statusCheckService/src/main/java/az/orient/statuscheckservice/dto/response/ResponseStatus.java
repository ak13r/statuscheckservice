package az.orient.statuscheckservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ResponseStatus {
    private int code;
    private String message;

    private static final Integer STATUS_CODE = 1;
    private static final String SUCCESS_MESSAGE = "success";

    public static ResponseStatus success() {
        return new ResponseStatus(STATUS_CODE, SUCCESS_MESSAGE);
    }
}
