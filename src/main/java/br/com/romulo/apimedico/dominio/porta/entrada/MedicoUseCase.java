package br.com.romulo.apimedico.dominio.porta.entrada;

import br.com.romulo.apimedico.dominio.modelo.Especialidade;
import br.com.romulo.apimedico.dominio.modelo.Endereco;
import br.com.romulo.apimedico.dominio.modelo.Medico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

//Porta de ENTRADA: contrato que os controllers usam
public interface MedicoUseCase {
 Medico cadastrar(String nome, String email, String telefone,
                  String crm, Especialidade especialidade, Endereco endereco);

 	Page<Medico> listar(Pageable paginacao);

 	Medico buscarPorId(Long id);

 	Medico atualizar(Long id, String nome, String telefone, Endereco endereco);

 	void excluir(Long id);
}