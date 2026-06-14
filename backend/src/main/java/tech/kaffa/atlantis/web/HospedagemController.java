package tech.kaffa.atlantis.web;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import tech.kaffa.atlantis.servico.AcomodacaoService;
import tech.kaffa.atlantis.servico.ClienteService;
import tech.kaffa.atlantis.servico.HospedagemService;
import tech.kaffa.atlantis.web.form.HospedagemForm;

@Controller
@RequestMapping("/hospedagens")
public class HospedagemController {

    private final HospedagemService hospedagemService;
    private final ClienteService clienteService;
    private final AcomodacaoService acomodacaoService;

    public HospedagemController(HospedagemService hospedagemService,
                                ClienteService clienteService,
                                AcomodacaoService acomodacaoService) {
        this.hospedagemService = hospedagemService;
        this.clienteService = clienteService;
        this.acomodacaoService = acomodacaoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("ativas", hospedagemService.listarAtivas());
        model.addAttribute("historico", hospedagemService.listarTodas());
        return "hospedagens/lista";
    }

    @GetMapping("/novo")
    public String formulario(Model model) {
        model.addAttribute("hospedagemForm", new HospedagemForm());
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("acomodacoes", acomodacaoService.listarTodas());
        return "hospedagens/form";
    }

    @PostMapping
    public String registrar(@Valid @ModelAttribute("hospedagemForm") HospedagemForm form,
                            BindingResult result,
                            Model model,
                            RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("clientes", clienteService.listarTodos());
            model.addAttribute("acomodacoes", acomodacaoService.listarTodas());
            return "hospedagens/form";
        }
        try {
            hospedagemService.registrar(form);
            ra.addFlashAttribute("mensagem", "Hospedagem registrada com sucesso.");
        } catch (IllegalStateException e) {
            ra.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/hospedagens";
    }

    @PostMapping("/{id}/encerrar")
    public String encerrar(@PathVariable Long id, RedirectAttributes ra) {
        hospedagemService.encerrar(id);
        ra.addFlashAttribute("mensagem", "Check-out realizado.");
        return "redirect:/hospedagens";
    }
}
