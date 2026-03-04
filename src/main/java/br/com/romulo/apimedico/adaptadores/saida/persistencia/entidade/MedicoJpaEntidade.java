package br.com.romulo.apimedico.adaptadores.saida.persistencia.entidade;

import br.com.romulo.apimedico.dominio.modelo.Endereco;
import br.com.romulo.apimedico.dominio.modelo.Especialidade;
import br.com.romulo.apimedico.dominio.modelo.Medico;
import jakarta.persistence.*;
import lombok.*;

// Entidade JPA isolada do domínio — o domínio nunca depende dela
@Table(name = "medicos")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MedicoJpaEntidade {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String crm;

    @Enumerated(EnumType.STRING)
    private Especialidade especialidade;

    private String logradouro;
    private String bairro;
    private String cep;
    private String numero;
    private String complemento;
    private String cidade;
    private String uf;
    private Boolean ativo;

    // Converte domínio → entidade JPA
    public static MedicoJpaEntidade de(Medico medico) {
        var e = new MedicoJpaEntidade();
        e.id = medico.getId();
        e.nome = medico.getNome();
        e.email = medico.getEmail();
        e.telefone = medico.getTelefone();
        e.crm = medico.getCrm();
        e.especialidade = medico.getEspecialidade();
        e.ativo = medico.isAtivo();
        var end = medico.getEndereco();
        e.logradouro = end.getLogradouro();
        e.bairro = end.getBairro();
        e.cep = end.getCep();
        e.numero = end.getNumero();
        e.complemento = end.getComplemento();
        e.cidade = end.getCidade();
        e.uf = end.getUf();
        return e;
    }

    // Converte entidade JPA → domínio
    public Medico toDominio() {
        var endereco = new Endereco(logradouro, bairro, cep, numero, complemento, cidade, uf);
        return new Medico(id, nome, email, telefone, crm, especialidade, endereco, ativo);
    }
}
