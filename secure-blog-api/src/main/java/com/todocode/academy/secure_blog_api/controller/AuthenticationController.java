package com.todocode.academy.secure_blog_api.controller;

import com.todocode.academy.secure_blog_api.dto.AuthLoginRequestDTO;
import com.todocode.academy.secure_blog_api.dto.AuthResponseDTO;
import com.todocode.academy.secure_blog_api.service.UserDetailsServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthenticationController {
    private final UserDetailsServiceImpl userDetailsService;

    //Todas estas requests y responses vamos a tratarlas como dto
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody @Valid AuthLoginRequestDTO userResquest){
        return new ResponseEntity<>(this.userDetailsService.loginUser(userResquest), HttpStatus.OK);
    }
}
