package br.com.romulo.apimedico.adaptadores.saida.seguranca;

import br.com.romulo.apimedico.dominio.porta.saida.UsuarioRepositoryPort;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class AutenticacaoService implements UserDetailsService {

    private final UsuarioRepositoryPort repositoryPort;

    public AutenticacaoService(UsuarioRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repositoryPort.buscarPorLogin(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + username));
    }
}