package tech.kaffa.atlantis.servico;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import tech.kaffa.atlantis.dominio.modelo.Cliente;
import tech.kaffa.atlantis.dominio.modelo.Documento;
import tech.kaffa.atlantis.dominio.modelo.Endereco;
import tech.kaffa.atlantis.dominio.modelo.Telefone;
import tech.kaffa.atlantis.repositorio.ClienteRepository;
import tech.kaffa.atlantis.web.form.DependenteForm;
import tech.kaffa.atlantis.web.form.DocumentoForm;
import tech.kaffa.atlantis.web.form.TelefoneForm;
import tech.kaffa.atlantis.web.form.TitularForm;

@Service
public class ClienteService {

    private final ClienteRepository repositorio;

    public ClienteService(ClienteRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<Cliente> listarTitulares() {
        return repositorio.findByTitularIsNullOrderByNomeAsc();
    }

    public List<Cliente> listarTodos() {
        return repositorio.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cliente nao encontrado: " + id));
    }

    @Transactional
    public Cliente cadastrarTitular(TitularForm form) {
        Cliente titular = new Cliente(form.getNome(), form.getNomeSocial(), form.getDataNascimento());

        if (temEndereco(form)) {
            titular.setEndereco(new Endereco(
                    form.getRua(), form.getBairro(), form.getCidade(),
                    form.getEstado(), form.getPais(), form.getCodigoPostal()));
        }

        if (StringUtils.hasText(form.getTelefoneNumero())) {
            titular.adicionarTelefone(new Telefone(form.getTelefoneDdd(), form.getTelefoneNumero()));
        }

        return repositorio.save(titular);
    }

    @Transactional
    public Cliente cadastrarDependente(DependenteForm form) {
        Cliente titular = buscarPorId(form.getTitularId());
        Cliente dependente = new Cliente(form.getNome(), form.getNomeSocial(), form.getDataNascimento());
        titular.adicionarDependente(dependente);
        repositorio.save(titular);
        return dependente;
    }

    @Transactional
    public void adicionarDocumento(DocumentoForm form) {
        Cliente cliente = buscarPorId(form.getClienteId());
        cliente.adicionarDocumento(new Documento(form.getNumero(), form.getTipo(), form.getDataExpedicao()));
        repositorio.save(cliente);
    }

    @Transactional
    public void adicionarTelefone(TelefoneForm form) {
        Cliente cliente = buscarPorId(form.getClienteId());
        cliente.adicionarTelefone(new Telefone(form.getDdd(), form.getNumero()));
        repositorio.save(cliente);
    }

    @Transactional
    public void remover(Long id) {
        repositorio.deleteById(id);
    }

    private boolean temEndereco(TitularForm form) {
        return StringUtils.hasText(form.getRua())
                || StringUtils.hasText(form.getCidade())
                || StringUtils.hasText(form.getCodigoPostal());
    }
}
