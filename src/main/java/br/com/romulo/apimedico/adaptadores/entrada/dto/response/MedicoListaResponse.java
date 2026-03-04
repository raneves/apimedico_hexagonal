package br.com.romulo.apimedico.adaptadores.entrada.dto.response;

import br.com.romulo.apimedico.dominio.modelo.Especialidade;
import br.com.romulo.apimedico.dominio.modelo.Medico;

public record MedicoListaResponse(Long id, String nome, String email,
                                   String crm, Especialidade especialidade) {
    public static MedicoListaResponse de(Medico medico) {
        return new MedicoListaResponse(medico.getId(), medico.getNome(),
                medico.getEmail(), medico.getCrm(), medico.getEspecialidade());
    }
}
