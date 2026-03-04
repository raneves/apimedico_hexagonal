package br.com.romulo.apimedico.dominio.porta.saida;

import br.com.romulo.apimedico.dominio.modelo.Medico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

//Porta de SAÍDA: contrato que o domínio exige para persistência
public interface MedicoRepositoryPort {
	 Medico salvar(Medico medico);
	 Optional<Medico> buscarPorId(Long id);
	 Page<Medico> listarAtivos(Pageable paginacao);
}