package edu.controller;

import edu.model.dto.request.UserRegister;
import edu.model.dto.response.ApiDataResponse;
import edu.model.entity.Users;
import edu.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auths")
public class AuthController {
    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<ApiDataResponse<Users>> registerUser(@RequestBody UserRegister userRegister) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Register user successfully!",
                userService.registerUser(userRegister),
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }
}
