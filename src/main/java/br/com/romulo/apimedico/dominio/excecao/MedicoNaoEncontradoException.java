package br.com.romulo.apimedico.dominio.excecao;

public class MedicoNaoEncontradoException extends RuntimeException {
    public MedicoNaoEncontradoException(Long id) {
        super("Médico não encontrado com id: " + id);
    }
}