package ir.maktabsharif.CW11dec.controller;

import ir.maktabsharif.CW11dec.dto.AuthRequest;
import ir.maktabsharif.CW11dec.dto.AuthResponse;
import ir.maktabsharif.CW11dec.dto.RegisterDto;
import ir.maktabsharif.CW11dec.sevice.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    @Autowired
    public AuthController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/register")
    public ResponseEntity<RegisterDto> register(@Valid @RequestBody RegisterDto register) {

        RegisterDto response = userService.register(register);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest request){

        AuthResponse response = userService.login(request);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
