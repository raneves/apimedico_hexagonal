package br.com.romulo.apimedico.adaptadores.entrada;


import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.romulo.apimedico.adaptadores.entrada.dto.request.AutenticacaoRequest;
import br.com.romulo.apimedico.adaptadores.entrada.dto.response.TokenResponse;
import br.com.romulo.apimedico.adaptadores.saida.seguranca.TokenService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/requisitar-token")

public class AutenticacaoController {
	private final AuthenticationManager manager;
    private final TokenService tokenService;

    public AutenticacaoController(AuthenticationManager manager, TokenService tokenService) {
        this.manager = manager;
        this.tokenService = tokenService;
    }

    @PostMapping
    public ResponseEntity<TokenResponse> efetuarLogin(@RequestBody @Valid AutenticacaoRequest request) {
        var authToken = new UsernamePasswordAuthenticationToken(request.login(), request.senha());
        var authentication = manager.authenticate(authToken);
        var token = tokenService.gerarToken((UserDetails) authentication.getPrincipal());
        return ResponseEntity.ok(new TokenResponse(token));
    }	
}
