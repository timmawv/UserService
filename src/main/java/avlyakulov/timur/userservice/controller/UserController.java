package avlyakulov.timur.userservice.controller;

import avlyakulov.timur.userservice.dto.UserDto;
import avlyakulov.timur.userservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping(path = "/users")
    public List<UserDto> getUsers() {
        return userService.getUsers();
    }
}
