package Oxxo.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

import Oxxo.dto.RegistroRequest;
import Oxxo.dto.UsuarioRegistroResponseDTO;
import Oxxo.service.AuthService;
import Oxxo.dto.LoginResponse;
import Oxxo.dto.LoginRequest;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/registro")
    public ResponseEntity<UsuarioRegistroResponseDTO> registrarUsuario(
            @Valid @RequestBody RegistroRequest request){

        UsuarioRegistroResponseDTO respuesta =
                authService.registrarUsuario(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(respuesta);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        LoginResponse respuesta = authService.login(request);

        return ResponseEntity.ok(respuesta);
    }

}
