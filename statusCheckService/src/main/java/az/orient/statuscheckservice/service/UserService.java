package az.orient.statuscheckservice.service;

import az.orient.statuscheckservice.dto.request.ReqUser;
import az.orient.statuscheckservice.dto.response.Response;

public interface UserService {
    Response registrationUser(ReqUser reqUser);


    Response updateUser(ReqUser reqUser);

    Response checkToken(String token);
}
