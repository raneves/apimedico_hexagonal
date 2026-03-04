package br.com.romulo.apimedico.adaptadores.entrada.dto.response;

import br.com.romulo.apimedico.dominio.modelo.Endereco;
import br.com.romulo.apimedico.dominio.modelo.Especialidade;
import br.com.romulo.apimedico.dominio.modelo.Medico;

public record MedicoResponse(Long id, String nome, String email, String crm,
                              String telefone, Especialidade especialidade, Endereco endereco) {
    public static MedicoResponse de(Medico medico) {
        return new MedicoResponse(medico.getId(), medico.getNome(), medico.getEmail(),
                medico.getCrm(), medico.getTelefone(), medico.getEspecialidade(), medico.getEndereco());
    }
}
