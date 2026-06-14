package tech.kaffa.atlantis.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tech.kaffa.atlantis.api.dto.DashboardDTO;
import tech.kaffa.atlantis.api.dto.HospedagemDTO;
import tech.kaffa.atlantis.servico.AcomodacaoService;
import tech.kaffa.atlantis.servico.ClienteService;
import tech.kaffa.atlantis.servico.HospedagemService;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardApiController {

    private final ClienteService clienteService;
    private final AcomodacaoService acomodacaoService;
    private final HospedagemService hospedagemService;

    public DashboardApiController(ClienteService clienteService,
                                  AcomodacaoService acomodacaoService,
                                  HospedagemService hospedagemService) {
        this.clienteService = clienteService;
        this.acomodacaoService = acomodacaoService;
        this.hospedagemService = hospedagemService;
    }

    @GetMapping
    public DashboardDTO resumo() {
        List<HospedagemDTO> ativas = hospedagemService.listarAtivas().stream()
                .map(HospedagemDTO::de).toList();
        return new DashboardDTO(
                clienteService.listarTitulares().size(),
                clienteService.listarTodos().size(),
                acomodacaoService.listarTodas().size(),
                ativas.size(),
                ativas);
    }
}
