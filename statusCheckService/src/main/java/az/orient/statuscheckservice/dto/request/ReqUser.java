package az.orient.statuscheckservice.dto.request;

import lombok.Data;

@Data
public class ReqUser {
    private String name;
    private String surname;
    private String email;
    private String token;
    private String password;

}
