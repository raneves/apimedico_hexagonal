package br.com.romulo.apimedico.adaptadores.saida.persistencia;



import br.com.romulo.apimedico.dominio.modelo.Medico;
import br.com.romulo.apimedico.dominio.porta.saida.MedicoRepositoryPort;
import br.com.romulo.apimedico.adaptadores.saida.persistencia.entidade.MedicoJpaEntidade;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import java.util.Optional;

// Implementa a porta de saída — o domínio só conhece a interface, nunca esta classe
@Component
public class MedicoRepositoryAdapter implements MedicoRepositoryPort {

    private final JpaMedicoRepository jpaRepository;

    public MedicoRepositoryAdapter(JpaMedicoRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Medico salvar(Medico medico) {
        var entidade = MedicoJpaEntidade.de(medico);
        var salvo = jpaRepository.save(entidade);
        return salvo.toDominio();
    }

    @Override
    public Optional<Medico> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(MedicoJpaEntidade::toDominio);
    }

    @Override
    public Page<Medico> listarAtivos(Pageable paginacao) {
        return jpaRepository.findAllByAtivoTrue(paginacao).map(MedicoJpaEntidade::toDominio);
    }
}