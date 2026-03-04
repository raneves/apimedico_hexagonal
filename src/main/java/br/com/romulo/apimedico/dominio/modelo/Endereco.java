package br.com.romulo.apimedico.dominio.modelo;

import lombok.Getter;

@Getter
public class Endereco {

    private String logradouro;
    private String bairro;
    private String cep;
    private String numero;
    private String complemento;
    private String cidade;
    private String uf;

    public Endereco(String logradouro,
                    String bairro,
                    String cep,
                    String numero,
                    String complemento,
                    String cidade,
                    String uf) {

        this.logradouro = logradouro;
        this.bairro = bairro;
        this.cep = cep;
        this.numero = numero;
        this.complemento = complemento;
        this.cidade = cidade;
        this.uf = uf;
    }
}