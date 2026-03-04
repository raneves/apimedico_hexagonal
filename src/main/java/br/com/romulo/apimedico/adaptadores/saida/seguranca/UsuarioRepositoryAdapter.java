package br.com.romulo.apimedico.adaptadores.saida.seguranca;

import br.com.romulo.apimedico.dominio.porta.saida.UsuarioRepositoryPort;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import java.util.Optional;

@Component
public class UsuarioRepositoryAdapter implements UsuarioRepositoryPort {

    private final JpaUsuarioRepository jpaRepository;

    public UsuarioRepositoryAdapter(JpaUsuarioRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<UserDetails> buscarPorLogin(String login) {
    	return jpaRepository.findByLogin(login).map(e -> (UserDetails) e);
    }
}