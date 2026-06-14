package tech.kaffa.atlantis.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import tech.kaffa.atlantis.servico.AcomodacaoService;

@Controller
@RequestMapping("/acomodacoes")
public class AcomodacaoController {

    private final AcomodacaoService acomodacaoService;

    public AcomodacaoController(AcomodacaoService acomodacaoService) {
        this.acomodacaoService = acomodacaoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("acomodacoes", acomodacaoService.listarTodas());
        return "acomodacoes/lista";
    }
}
