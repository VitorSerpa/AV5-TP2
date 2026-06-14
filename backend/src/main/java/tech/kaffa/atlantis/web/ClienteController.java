package tech.kaffa.atlantis.web;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import tech.kaffa.atlantis.dominio.enums.TipoDocumento;
import tech.kaffa.atlantis.servico.ClienteService;
import tech.kaffa.atlantis.web.form.DependenteForm;
import tech.kaffa.atlantis.web.form.DocumentoForm;
import tech.kaffa.atlantis.web.form.TelefoneForm;
import tech.kaffa.atlantis.web.form.TitularForm;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("titulares", clienteService.listarTitulares());
        return "clientes/lista";
    }

    // ----- Titular -----

    @GetMapping("/novo")
    public String formularioTitular(Model model) {
        model.addAttribute("titularForm", new TitularForm());
        return "clientes/form-titular";
    }

    @PostMapping
    public String salvarTitular(@Valid @ModelAttribute("titularForm") TitularForm form,
                                BindingResult result,
                                RedirectAttributes ra) {
        if (result.hasErrors()) {
            return "clientes/form-titular";
        }
        var titular = clienteService.cadastrarTitular(form);
        ra.addFlashAttribute("mensagem", "Titular cadastrado com sucesso.");
        return "redirect:/clientes/" + titular.getId();
    }

    // ----- Detalhe -----

    @GetMapping("/{id}")
    public String detalhe(@PathVariable Long id, Model model) {
        model.addAttribute("cliente", clienteService.buscarPorId(id));
        model.addAttribute("documentoForm", novoDocumentoForm(id));
        model.addAttribute("telefoneForm", novoTelefoneForm(id));
        model.addAttribute("tiposDocumento", TipoDocumento.values());
        return "clientes/detalhe";
    }

    // ----- Dependente -----

    @GetMapping("/{titularId}/dependentes/novo")
    public String formularioDependente(@PathVariable Long titularId, Model model) {
        DependenteForm form = new DependenteForm();
        form.setTitularId(titularId);
        model.addAttribute("dependenteForm", form);
        model.addAttribute("titular", clienteService.buscarPorId(titularId));
        return "clientes/form-dependente";
    }

    @PostMapping("/dependentes")
    public String salvarDependente(@Valid @ModelAttribute("dependenteForm") DependenteForm form,
                                   BindingResult result,
                                   Model model,
                                   RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("titular", clienteService.buscarPorId(form.getTitularId()));
            return "clientes/form-dependente";
        }
        clienteService.cadastrarDependente(form);
        ra.addFlashAttribute("mensagem", "Dependente cadastrado com sucesso.");
        return "redirect:/clientes/" + form.getTitularId();
    }

    // ----- Documentos / Telefones -----

    @PostMapping("/documentos")
    public String adicionarDocumento(@Valid @ModelAttribute("documentoForm") DocumentoForm form,
                                     RedirectAttributes ra) {
        clienteService.adicionarDocumento(form);
        ra.addFlashAttribute("mensagem", "Documento adicionado.");
        return "redirect:/clientes/" + form.getClienteId();
    }

    @PostMapping("/telefones")
    public String adicionarTelefone(@Valid @ModelAttribute("telefoneForm") TelefoneForm form,
                                    RedirectAttributes ra) {
        clienteService.adicionarTelefone(form);
        ra.addFlashAttribute("mensagem", "Telefone adicionado.");
        return "redirect:/clientes/" + form.getClienteId();
    }

    @PostMapping("/{id}/remover")
    public String remover(@PathVariable Long id, RedirectAttributes ra) {
        clienteService.remover(id);
        ra.addFlashAttribute("mensagem", "Cliente removido.");
        return "redirect:/clientes";
    }

    private DocumentoForm novoDocumentoForm(Long clienteId) {
        DocumentoForm f = new DocumentoForm();
        f.setClienteId(clienteId);
        return f;
    }

    private TelefoneForm novoTelefoneForm(Long clienteId) {
        TelefoneForm f = new TelefoneForm();
        f.setClienteId(clienteId);
        return f;
    }
}
