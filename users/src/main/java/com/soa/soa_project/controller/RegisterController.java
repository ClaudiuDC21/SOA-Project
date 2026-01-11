package com.soa.soa_project.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.soa.soa_project.service.AuthUserService;
import com.soa.user.dto.UserDataDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("register")
public class RegisterController {
    @Autowired
    protected AuthUserService userService;

    @PostMapping
    public ResponseEntity<?> updateUser(@RequestBody UserDataDto registerInfo) throws JsonProcessingException {
        return ResponseEntity.ok(userService.updateUser(registerInfo));
    }
}
