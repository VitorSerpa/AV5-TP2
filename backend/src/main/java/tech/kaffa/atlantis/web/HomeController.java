package tech.kaffa.atlantis.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import tech.kaffa.atlantis.servico.AcomodacaoService;
import tech.kaffa.atlantis.servico.ClienteService;
import tech.kaffa.atlantis.servico.HospedagemService;

@Controller
public class HomeController {

    private final ClienteService clienteService;
    private final AcomodacaoService acomodacaoService;
    private final HospedagemService hospedagemService;

    public HomeController(ClienteService clienteService,
                          AcomodacaoService acomodacaoService,
                          HospedagemService hospedagemService) {
        this.clienteService = clienteService;
        this.acomodacaoService = acomodacaoService;
        this.hospedagemService = hospedagemService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("totalTitulares", clienteService.listarTitulares().size());
        model.addAttribute("totalClientes", clienteService.listarTodos().size());
        model.addAttribute("totalAcomodacoes", acomodacaoService.listarTodas().size());
        model.addAttribute("hospedagensAtivas", hospedagemService.listarAtivas());
        return "dashboard";
    }
}
