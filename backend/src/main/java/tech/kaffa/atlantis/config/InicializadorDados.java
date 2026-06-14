package tech.kaffa.atlantis.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import tech.kaffa.atlantis.servico.AcomodacaoService;

/**
 * Na inicializacao da aplicacao, garante que o catalogo de acomodacoes esteja
 * presente no banco, construindo-o via as classes Diretoras (padrao Builder).
 */
@Component
public class InicializadorDados implements CommandLineRunner {

    private final AcomodacaoService acomodacaoService;

    public InicializadorDados(AcomodacaoService acomodacaoService) {
        this.acomodacaoService = acomodacaoService;
    }

    @Override
    public void run(String... args) {
        acomodacaoService.inicializarCatalogo();
    }
}
