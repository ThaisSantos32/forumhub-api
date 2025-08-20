package com.forumhub.api.controller;

import com.forumhub.api.security.TokenService;
import com.forumhub.api.usuario.Usuario;
import com.forumhub.api.usuario.UsuarioRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacaoController {

    private final AuthenticationManager manager;
    private final TokenService tokenService;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AutenticacaoController(
            AuthenticationManager manager,
            TokenService tokenService,
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.manager = manager;
        this.tokenService = tokenService;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }


    // Usar um DTO e adicionar validações para garantir que o Login/Senha não são inválidos
    @PostMapping
    public String efetuarLogin(@RequestBody Usuario usuario) {
        var authenticationToken = new UsernamePasswordAuthenticationToken(
                usuario.getLogin(),
                usuario.getSenha()
        );
        var authentication = manager.authenticate(authenticationToken);
        return tokenService.gerarToken((Usuario) authentication.getPrincipal());
    }
}