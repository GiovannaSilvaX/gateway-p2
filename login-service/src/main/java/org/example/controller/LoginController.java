package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.LoginDto;
import org.example.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class LoginController {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public LoginController(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping
    public String login(@RequestBody @Valid LoginDto loginDto) {
        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                loginDto.username(), loginDto.password());
        var authentication = authenticationManager.authenticate(authToken);
        var user = (UserDetails) authentication.getPrincipal();
        return jwtService.generateToken(user);
    }

    @GetMapping("/protegida")
    public String rotaProtegida() {
        return "Acesso autorizado!";
    }
}
