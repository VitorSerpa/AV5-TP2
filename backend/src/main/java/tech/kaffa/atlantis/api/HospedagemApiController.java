package tech.kaffa.atlantis.api;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import tech.kaffa.atlantis.api.dto.HospedagemDTO;
import tech.kaffa.atlantis.servico.HospedagemService;
import tech.kaffa.atlantis.web.form.HospedagemForm;

@RestController
@RequestMapping("/api/hospedagens")
public class HospedagemApiController {

    private final HospedagemService hospedagemService;

    public HospedagemApiController(HospedagemService hospedagemService) {
        this.hospedagemService = hospedagemService;
    }

    @GetMapping
    public List<HospedagemDTO> listar() {
        return hospedagemService.listarTodas().stream().map(HospedagemDTO::de).toList();
    }

    @GetMapping("/ativas")
    public List<HospedagemDTO> listarAtivas() {
        return hospedagemService.listarAtivas().stream().map(HospedagemDTO::de).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public HospedagemDTO registrar(@Valid @RequestBody HospedagemForm form) {
        return HospedagemDTO.de(hospedagemService.registrar(form));
    }

    @PatchMapping("/{id}/encerrar")
    public void encerrar(@PathVariable Long id) {
        hospedagemService.encerrar(id);
    }
}
