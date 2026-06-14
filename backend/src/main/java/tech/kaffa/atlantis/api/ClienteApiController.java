package tech.kaffa.atlantis.api;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import tech.kaffa.atlantis.api.dto.ClienteDetalheDTO;
import tech.kaffa.atlantis.api.dto.ClienteResumoDTO;
import tech.kaffa.atlantis.dominio.modelo.Cliente;
import tech.kaffa.atlantis.servico.ClienteService;
import tech.kaffa.atlantis.web.form.DependenteForm;
import tech.kaffa.atlantis.web.form.DocumentoForm;
import tech.kaffa.atlantis.web.form.TelefoneForm;
import tech.kaffa.atlantis.web.form.TitularForm;

@RestController
@RequestMapping("/api/clientes")
public class ClienteApiController {

    private final ClienteService clienteService;

    public ClienteApiController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping("/titulares")
    public List<ClienteResumoDTO> listarTitulares() {
        return clienteService.listarTitulares().stream().map(ClienteResumoDTO::de).toList();
    }

    @GetMapping
    public List<ClienteResumoDTO> listarTodos() {
        return clienteService.listarTodos().stream().map(ClienteResumoDTO::de).toList();
    }

    @GetMapping("/{id}")
    public ClienteDetalheDTO buscar(@PathVariable Long id) {
        return ClienteDetalheDTO.de(clienteService.buscarPorId(id));
    }

    @PostMapping("/titulares")
    @ResponseStatus(HttpStatus.CREATED)
    public ClienteDetalheDTO criarTitular(@Valid @RequestBody TitularForm form) {
        Cliente titular = clienteService.cadastrarTitular(form);
        return ClienteDetalheDTO.de(clienteService.buscarPorId(titular.getId()));
    }

    @PostMapping("/{titularId}/dependentes")
    @ResponseStatus(HttpStatus.CREATED)
    public ClienteDetalheDTO criarDependente(@PathVariable Long titularId,
                                             @Valid @RequestBody DependenteForm form) {
        form.setTitularId(titularId);
        clienteService.cadastrarDependente(form);
        // Devolve o titular atualizado (com o novo dependente na lista).
        return ClienteDetalheDTO.de(clienteService.buscarPorId(titularId));
    }

    @PostMapping("/{id}/documentos")
    public ClienteDetalheDTO adicionarDocumento(@PathVariable Long id,
                                                @Valid @RequestBody DocumentoForm form) {
        form.setClienteId(id);
        clienteService.adicionarDocumento(form);
        return ClienteDetalheDTO.de(clienteService.buscarPorId(id));
    }

    @PostMapping("/{id}/telefones")
    public ClienteDetalheDTO adicionarTelefone(@PathVariable Long id,
                                               @Valid @RequestBody TelefoneForm form) {
        form.setClienteId(id);
        clienteService.adicionarTelefone(form);
        return ClienteDetalheDTO.de(clienteService.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        clienteService.remover(id);
    }
}
