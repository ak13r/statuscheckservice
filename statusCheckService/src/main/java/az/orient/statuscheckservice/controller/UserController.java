package az.orient.statuscheckservice.controller;

import az.orient.statuscheckservice.dto.request.ReqUser;
import az.orient.statuscheckservice.dto.response.Response;
import az.orient.statuscheckservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class UserController {

    public final UserService userService;

    @PostMapping("/create")
    public Response registrationUser(@RequestBody ReqUser reqUser) {
        return userService.registrationUser(reqUser);
    }


    @PostMapping("/update")
    public Response updateUser(@RequestBody ReqUser reqUser){
        return userService.updateUser(reqUser);
    }


    @GetMapping("/check-token")
    public Response checkToken(@RequestParam String token) {
        return userService.checkToken(token);
    }
}
