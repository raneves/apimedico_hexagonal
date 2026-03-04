package br.com.romulo.apimedico.adaptadores.saida.seguranca;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

interface JpaUsuarioRepository extends JpaRepository<UsuarioJpaEntidade, Long> {
    Optional<UsuarioJpaEntidade> findByLogin(String login); // ← retorna a entidade, não UserDetails
}
