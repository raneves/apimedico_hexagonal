package br.com.romulo.apimedico.adaptadores.saida.seguranca;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    private final TokenService tokenService;
    private final UsuarioRepositoryAdapter usuarioAdapter;

    public SecurityFilter(TokenService tokenService, UsuarioRepositoryAdapter usuarioAdapter) {
        this.tokenService = tokenService;
        this.usuarioAdapter = usuarioAdapter;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain chain) throws ServletException, IOException {
        var token = recuperarToken(request);
        if (token != null) {
            var subject = tokenService.getSubject(token);
            var usuario = usuarioAdapter.buscarPorLogin(subject)
                    .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
            var auth = new UsernamePasswordAuthenticationToken(usuario, null, usuario.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(auth);
        }
        chain.doFilter(request, response);
    }

    private String recuperarToken(HttpServletRequest request) {
        var header = request.getHeader("Authorization");
        return header != null ? header.replace("Bearer ", "") : null;
    }
}
