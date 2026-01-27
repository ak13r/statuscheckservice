package az.orient.statuscheckservice.service.impl;

import az.orient.statuscheckservice.MyException.CheckException;
import az.orient.statuscheckservice.MyException.ExceptionConst;
import az.orient.statuscheckservice.dto.request.ReqUser;
import az.orient.statuscheckservice.dto.response.Response;
import az.orient.statuscheckservice.dto.response.ResponseStatus;
import az.orient.statuscheckservice.entity.User;
import az.orient.statuscheckservice.enums.EnumStatus;
import az.orient.statuscheckservice.repository.DataUserRepo;
import az.orient.statuscheckservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    public final DataUserRepo dataUserRepo;

    @Override
    public Response registrationUser(ReqUser reqUser) {
        Response response = new Response();
        try {
            if (reqUser == null) {
                throw new CheckException(ExceptionConst.INVALID_REQUEST_DATA, "Invalid request data");
            }
            User user = User.builder()
                    .name(reqUser.getName())
                    .surname(reqUser.getSurname())
                    .email(reqUser.getEmail())
                    .status(EnumStatus.PENDING.getValue())
                    .createDate(new Date())
                    .build();

            dataUserRepo.save(user);
            response.setStatus(ResponseStatus.success());
        } catch (CheckException e) {
            response.setStatus(new ResponseStatus(e.getCode(), e.getMessage()));
        }
        return response;
    }

    @Override
    public Response updateUser(ReqUser reqUser) {
        Response response = new Response();
        try {
            if (reqUser == null) {
                throw new CheckException(ExceptionConst.INVALID_REQUEST_DATA, "Invalid request data");
            }
            String token = reqUser.getToken();
            System.out.println(token);
            System.out.println(reqUser.getPassword());
            User user = dataUserRepo.findUserByToken(token);
            if (user == null) {
                throw new CheckException(ExceptionConst.STATUS_NOT_FOUND, "User not found");
            }
            user.setPassword(reqUser.getPassword());
            user.setToken(null);
            user.setTokenExpiredTime(null);
            user.setStatus(EnumStatus.SUCCESS.getValue());
            dataUserRepo.save(user);
            response.setStatus(ResponseStatus.success());
        } catch (CheckException e) {
            response.setStatus(new ResponseStatus(e.getCode(), e.getMessage()));

        } catch (Exception e) {
            response.setStatus(new ResponseStatus(ExceptionConst.INTERNAL_EXCEPTION, "Internal exception"));
        }
        return response;
    }

    @Override
    public Response checkToken(String token) {
        Response response = new Response();
        try {
            User user = dataUserRepo.findUserByToken(token);

            if (user == null) {
                throw new CheckException(ExceptionConst.SESSION_ENDED, "Session has ended");
            }

            if (user.getTokenExpiredTime().isBefore(LocalDateTime.now())) {
                throw new CheckException(ExceptionConst.TOKEN_EXPIRED, "Link expired");
            }

            response.setStatus(ResponseStatus.success());
        } catch (CheckException e) {
            response.setStatus(new ResponseStatus(e.getCode(), e.getMessage()));

        } catch (Exception e) {
            response.setStatus(new ResponseStatus(ExceptionConst.INTERNAL_EXCEPTION, "Internal exception"));
        }

        return response;
    }
}
