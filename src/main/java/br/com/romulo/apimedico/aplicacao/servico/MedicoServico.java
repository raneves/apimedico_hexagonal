package br.com.romulo.apimedico.aplicacao.servico;

import br.com.romulo.apimedico.dominio.excecao.MedicoNaoEncontradoException;
import br.com.romulo.apimedico.dominio.modelo.Endereco;
import br.com.romulo.apimedico.dominio.modelo.Especialidade;
import br.com.romulo.apimedico.dominio.modelo.Medico;
import br.com.romulo.apimedico.dominio.porta.entrada.MedicoUseCase;
import br.com.romulo.apimedico.dominio.porta.saida.MedicoRepositoryPort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MedicoServico implements MedicoUseCase {
	private final MedicoRepositoryPort repositoryPort;

    public MedicoServico(MedicoRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    @Transactional
    public Medico cadastrar(String nome, String email, String telefone,
                            String crm, Especialidade especialidade, Endereco endereco) {
        var medico = Medico.novo(nome, email, telefone, crm, especialidade, endereco);
        return repositoryPort.salvar(medico);
    }

    @Override
    public Page<Medico> listar(Pageable paginacao) {
        return repositoryPort.listarAtivos(paginacao);
    }

    @Override
    public Medico buscarPorId(Long id) {
        return repositoryPort.buscarPorId(id)
                .orElseThrow(() -> new MedicoNaoEncontradoException(id));
    }

    @Override
    @Transactional
    public Medico atualizar(Long id, String nome, String telefone, Endereco endereco) {
        var medico = buscarPorId(id);
        medico.atualizar(nome, telefone, endereco);
        return repositoryPort.salvar(medico);
    }

    @Override
    @Transactional
    public void excluir(Long id) {
        var medico = buscarPorId(id);
        medico.excluir();
        repositoryPort.salvar(medico);
    }
}
