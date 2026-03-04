package br.com.romulo.apimedico.adaptadores.entrada;


import br.com.romulo.apimedico.adaptadores.entrada.dto.request.AtualizarMedicoRequest;
import br.com.romulo.apimedico.adaptadores.entrada.dto.request.CadastrarMedicoRequest;
import br.com.romulo.apimedico.adaptadores.entrada.dto.response.MedicoListaResponse;
import br.com.romulo.apimedico.adaptadores.entrada.dto.response.MedicoResponse;
import br.com.romulo.apimedico.dominio.modelo.Endereco;
import br.com.romulo.apimedico.dominio.porta.entrada.MedicoUseCase;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;


@RestController
@RequestMapping("medicos")
public class MedicoController {
	 
	 	private final MedicoUseCase medicoUseCase;

	    public MedicoController(MedicoUseCase medicoUseCase) {
	        this.medicoUseCase = medicoUseCase;
	    }
	
	    @PostMapping
	    public ResponseEntity<MedicoResponse> cadastrar(@RequestBody @Valid CadastrarMedicoRequest request,
	                                                     UriComponentsBuilder uriBuilder) {
	        var endereco = toEndereco(request.endereco());
	        var medico = medicoUseCase.cadastrar(request.nome(), request.email(), request.telefone(),
	                request.crm(), request.especialidade(), endereco);
	
	        var uri = uriBuilder.path("/medicos/{id}").buildAndExpand(medico.getId()).toUri();
	        return ResponseEntity.created(uri).body(MedicoResponse.de(medico));
	    }
	
	    @GetMapping
	    public ResponseEntity<Page<MedicoListaResponse>> listar(Pageable paginacao) {
	        var page = medicoUseCase.listar(paginacao).map(MedicoListaResponse::de);
	        return ResponseEntity.ok(page);
	    }
	
	    @GetMapping("/{id}")
	    public ResponseEntity<MedicoResponse> detalhar(@PathVariable Long id) {
	        var medico = medicoUseCase.buscarPorId(id);
	        return ResponseEntity.ok(MedicoResponse.de(medico));
	    }
	
	    @PutMapping
	    public ResponseEntity<MedicoResponse> atualizar(@RequestBody @Valid AtualizarMedicoRequest request) {
	        var endereco = request.endereco() != null ? toEndereco(request.endereco()) : null;
	        var medico = medicoUseCase.atualizar(request.id(), request.nome(), request.telefone(), endereco);
	        return ResponseEntity.ok(MedicoResponse.de(medico));
	    }
	
	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> excluir(@PathVariable Long id) {
	        medicoUseCase.excluir(id);
	        return ResponseEntity.noContent().build();
	    }
	
	    private Endereco toEndereco(br.com.romulo.apimedico.adaptadores.entrada.dto.request.EnderecoRequest req) {
	        return new Endereco(req.logradouro(), req.bairro(), req.cep(),
	                req.numero(), req.complemento(), req.cidade(), req.uf());
	    }
}