package tech.kaffa.atlantis.servico;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tech.kaffa.atlantis.dominio.builder.Diretor;
import tech.kaffa.atlantis.dominio.builder.diretores.DiretorCasalSimples;
import tech.kaffa.atlantis.dominio.builder.diretores.DiretorFamiliaMais;
import tech.kaffa.atlantis.dominio.builder.diretores.DiretorFamiliaSimples;
import tech.kaffa.atlantis.dominio.builder.diretores.DiretorFamiliaSuper;
import tech.kaffa.atlantis.dominio.builder.diretores.DiretorSolteiroMais;
import tech.kaffa.atlantis.dominio.builder.diretores.DiretorSolteiroSimples;
import tech.kaffa.atlantis.dominio.modelo.Acomodacao;
import tech.kaffa.atlantis.repositorio.AcomodacaoRepository;

@Service
public class AcomodacaoService {

    private final AcomodacaoRepository repositorio;

    public AcomodacaoService(AcomodacaoRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<Acomodacao> listarTodas() {
        return repositorio.findAll();
    }

    public Acomodacao buscarPorId(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Acomodacao nao encontrada: " + id));
    }

    /**
     * Popula o catalogo de acomodacoes usando o padrao de projeto Builder.
     * Cada classe Diretora encapsula a "receita" de um tipo de acomodacao
     * (Tabela 1 da ATVIII). So insere o que ainda nao existe, sendo seguro
     * executar a cada inicializacao.
     */
    @Transactional
    public void inicializarCatalogo() {
        List<Diretor<Acomodacao>> diretores = List.of(
                new DiretorSolteiroSimples(),
                new DiretorSolteiroMais(),
                new DiretorCasalSimples(),
                new DiretorFamiliaSimples(),
                new DiretorFamiliaMais(),
                new DiretorFamiliaSuper());

        for (Diretor<Acomodacao> diretor : diretores) {
            Acomodacao acomodacao = diretor.construir();
            if (!repositorio.existsByNome(acomodacao.getNome())) {
                repositorio.save(acomodacao);
            }
        }
    }
}
