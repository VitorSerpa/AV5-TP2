package tech.kaffa.atlantis.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tech.kaffa.atlantis.api.dto.AcomodacaoDTO;
import tech.kaffa.atlantis.servico.AcomodacaoService;

@RestController
@RequestMapping("/api/acomodacoes")
public class AcomodacaoApiController {

    private final AcomodacaoService acomodacaoService;

    public AcomodacaoApiController(AcomodacaoService acomodacaoService) {
        this.acomodacaoService = acomodacaoService;
    }

    @GetMapping
    public List<AcomodacaoDTO> listar() {
        return acomodacaoService.listarTodas().stream().map(AcomodacaoDTO::de).toList();
    }
}
