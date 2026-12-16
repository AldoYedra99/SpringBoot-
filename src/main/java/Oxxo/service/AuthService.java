package Oxxo.service;

import Oxxo.dto.LoginRequest;
import Oxxo.dto.LoginResponse;
import Oxxo.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;

import Oxxo.dto.RegistroRequest;
import Oxxo.dto.UsuarioRegistroResponseDTO;
import Oxxo.model.Usuario;
import Oxxo.model.Rol;
import Oxxo.repository.UsuarioRepository;
import Oxxo.repository.RolRepository;
import Oxxo.security.JwtService;
import Oxxo.dto.LoginRequest;
import Oxxo.dto.LoginResponse;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(
            UsuarioRepository usuarioRepository,
            RolRepository rolRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService){

        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Transactional
    public UsuarioRegistroResponseDTO registrarUsuario(
            RegistroRequest request){

        if (usuarioRepository.existsByEmail(request.getEmail())){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El correo ya esta registrado"
            );
        }

        Rol rolUser = rolRepository.findByNombre("USER")
                .orElseThrow(() ->
                        new IllegalStateException(
                                "No existe el rol USER en la base de datos"
                        )
                );

        Usuario usuario = new Usuario();

        usuario.setNombre(request.getNombre());
        usuario.setEmail(request.getEmail());

        usuario.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        usuario.getRoles().add(rolUser);

        Usuario usuarioGuardado =
                usuarioRepository.save(usuario);

        return new UsuarioRegistroResponseDTO(
                (long)usuarioGuardado.getId(),
                usuarioGuardado.getNombre(),
                usuarioGuardado.getEmail(),
                "Usuario registrado correctamente"
        );
    }

    public LoginResponse login(LoginRequest request){
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getEmail().trim().toLowerCase(),
                                request.getPassword())
                );
        UserDetails usuario =
                (UserDetails) authentication.getPrincipal();

        String token = jwtService.generarToken(usuario);

        return new LoginResponse(
                token,
                "Bearer",
                usuario.getUsername()
        );
    }
}