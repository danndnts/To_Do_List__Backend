package com.todo.backend.controller;

import com.todo.backend.dto.LoginDTO;
import com.todo.backend.dto.RegisterDTO;
import com.todo.backend.model.User;
import com.todo.backend.repository.UserRepository;
import com.todo.backend.security.JWTService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

// Endpoints públicos de registro e login.
// No login, gera um token JWT para o usuário.

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JWTService jwtService;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @PostMapping("/register")
    public String register(@RequestBody RegisterDTO dto) {

        if (userRepository.findByEmail(dto.email()).isPresent())
            return "Email já existe";

        User user = User.builder()
                .email(dto.email())
                .senha(encoder.encode(dto.senha()))
                .build();

        userRepository.save(user);

        return "Registrado com sucesso!";
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginDTO dto) {

        User user = userRepository.findByEmail(dto.email())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!encoder.matches(dto.senha(), user.getSenha()))
            return "Senha incorreta";

        return jwtService.gerarToken(user);
    }
}
