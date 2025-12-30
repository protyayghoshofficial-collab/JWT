package com.jwt.demo.jwt.controller;

import com.jwt.demo.jwt.dto.AuthResponse;
import com.jwt.demo.jwt.dto.LoginRequest;
import com.jwt.demo.jwt.entity.UserEntity;
import com.jwt.demo.jwt.repo.UserRepository;
import com.jwt.demo.jwt.utill.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager manager;
    private final UserRepository repository;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;


    public AuthController(AuthenticationManager manager, UserRepository repository, PasswordEncoder encoder, JwtUtil jwtUtil) {
        this.manager = manager;
        this.repository = repository;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody LoginRequest loginRequest){
        if(repository.findByUsername(loginRequest.getUsername()).isPresent()){
            return ResponseEntity.badRequest().body("User already existed");
        }

        UserEntity userEntity=new UserEntity();

        userEntity.setUsername(loginRequest.getUsername());
        userEntity.setPassword(encoder.encode(loginRequest.getPassword()));
        userEntity.setRole("MEMBER");
        repository.save(userEntity);
        return new ResponseEntity<>("User created",HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest loginRequest){
        Authentication authentication=manager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername()
                        ,loginRequest.getPassword())
        );
        String token=jwtUtil.generateToken(authentication.getName());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
