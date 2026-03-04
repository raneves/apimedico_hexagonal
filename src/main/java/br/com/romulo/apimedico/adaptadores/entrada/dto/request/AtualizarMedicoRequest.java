package br.com.romulo.apimedico.adaptadores.entrada.dto.request;

import jakarta.validation.constraints.NotNull;

public record AtualizarMedicoRequest(
        @NotNull Long id,
        String nome,
        String telefone,
        EnderecoRequest endereco) {
}
