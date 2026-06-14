package tech.kaffa.atlantis.servico;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tech.kaffa.atlantis.dominio.modelo.Acomodacao;
import tech.kaffa.atlantis.dominio.modelo.Cliente;
import tech.kaffa.atlantis.dominio.modelo.Hospedagem;
import tech.kaffa.atlantis.repositorio.HospedagemRepository;
import tech.kaffa.atlantis.web.form.HospedagemForm;

@Service
public class HospedagemService {

    private final HospedagemRepository repositorio;
    private final ClienteService clienteService;
    private final AcomodacaoService acomodacaoService;

    public HospedagemService(HospedagemRepository repositorio,
                             ClienteService clienteService,
                             AcomodacaoService acomodacaoService) {
        this.repositorio = repositorio;
        this.clienteService = clienteService;
        this.acomodacaoService = acomodacaoService;
    }

    public List<Hospedagem> listarAtivas() {
        return repositorio.findByDataSaidaIsNullOrderByDataEntradaDesc();
    }

    public List<Hospedagem> listarTodas() {
        return repositorio.findAllByOrderByDataEntradaDesc();
    }

    /** Registra a hospedagem (check-in) de um cliente em uma acomodacao. */
    @Transactional
    public Hospedagem registrar(HospedagemForm form) {
        Cliente cliente = clienteService.buscarPorId(form.getClienteId());

        if (!repositorio.findByClienteIdAndDataSaidaIsNull(cliente.getId()).isEmpty()) {
            throw new IllegalStateException("O cliente ja possui uma hospedagem ativa.");
        }

        Acomodacao acomodacao = acomodacaoService.buscarPorId(form.getAcomodacaoId());
        LocalDate entrada = form.getDataEntrada() != null ? form.getDataEntrada() : LocalDate.now();

        return repositorio.save(new Hospedagem(cliente, acomodacao, entrada));
    }

    /** Encerra a hospedagem (check-out). */
    @Transactional
    public void encerrar(Long hospedagemId) {
        Hospedagem hospedagem = repositorio.findById(hospedagemId)
                .orElseThrow(() -> new IllegalArgumentException("Hospedagem nao encontrada: " + hospedagemId));
        hospedagem.encerrar(LocalDate.now());
        repositorio.save(hospedagem);
    }
}
