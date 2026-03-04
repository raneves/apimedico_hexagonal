package br.com.romulo.apimedico.dominio.porta.saida;

import org.springframework.security.core.userdetails.UserDetails;
import java.util.Optional;

// Porta de SAÍDA: contrato para busca de usuários
public interface UsuarioRepositoryPort {
    Optional<UserDetails> buscarPorLogin(String login);
}
