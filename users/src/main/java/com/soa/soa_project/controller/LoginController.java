package com.soa.soa_project.controller;

import com.soa.soa_project.dto.JwtDto;
import com.soa.soa_project.service.LoginService;
import com.soa.user.dto.LoginUserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("login")
public class LoginController {
    @Autowired
    protected LoginService loginService;

    @PostMapping
    public ResponseEntity<?> login(@RequestBody LoginUserDto input) {
        String jwt = loginService.authenticate(input);

        return ResponseEntity.ok(JwtDto.builder()
                .jwt(jwt).build());
    }
}
