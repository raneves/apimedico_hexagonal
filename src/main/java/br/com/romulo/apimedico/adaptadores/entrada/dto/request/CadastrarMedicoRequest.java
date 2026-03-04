package br.com.romulo.apimedico.adaptadores.entrada.dto.request;

import br.com.romulo.apimedico.dominio.modelo.Especialidade;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public record CadastrarMedicoRequest(
        @NotBlank String nome,
        @NotBlank @Email String email,
        @NotBlank String telefone,
        @NotNull @Pattern(regexp = "\\d{4,6}") String crm,
        @NotNull Especialidade especialidade,
        @NotNull @Valid EnderecoRequest endereco) {
}