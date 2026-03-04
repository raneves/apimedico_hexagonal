package br.com.romulo.apimedico.dominio.modelo;

import java.util.Objects;

import lombok.Getter;

@Getter
public class Medico {

    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String crm;
    private Especialidade especialidade;
    private Endereco endereco;
    private boolean ativo;

    public Medico(Long id,
                  String nome,
                  String email,
                  String telefone,
                  String crm,
                  Especialidade especialidade,
                  Endereco endereco,
                  boolean ativo) {

        this.id = id;
        this.nome = Objects.requireNonNull(nome);
        this.email = Objects.requireNonNull(email);
        this.telefone = Objects.requireNonNull(telefone);
        this.crm = Objects.requireNonNull(crm);
        this.especialidade = Objects.requireNonNull(especialidade);
        this.endereco = Objects.requireNonNull(endereco);
        this.ativo = ativo;
    }

    public static Medico novo(String nome,
                              String email,
                              String telefone,
                              String crm,
                              Especialidade especialidade,
                              Endereco endereco) {

        return new Medico(null, nome, email, telefone, crm, especialidade, endereco, true);
    }

    public void atualizar(String nome, String telefone, Endereco endereco) {
        if (nome != null) this.nome = nome;
        if (telefone != null) this.telefone = telefone;
        if (endereco != null) this.endereco = endereco;
    }

    public void excluir() {
        if (!ativo) {
            throw new IllegalStateException("Médico já está inativo");
        }
        this.ativo = false;
    }

    public void setId(Long id) {
        this.id = id;
    }
}