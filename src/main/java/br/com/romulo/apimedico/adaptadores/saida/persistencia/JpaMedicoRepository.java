package br.com.romulo.apimedico.adaptadores.saida.persistencia;

import br.com.romulo.apimedico.adaptadores.saida.persistencia.entidade.MedicoJpaEntidade;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

interface JpaMedicoRepository extends JpaRepository<MedicoJpaEntidade, Long> {
    Page<MedicoJpaEntidade> findAllByAtivoTrue(Pageable pageable);
}
