package tech.kaffa.atlantis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Ponto de entrada da aplicacao web Atlantis.
 *
 * <p>Evolucao do sistema CLI (ATVIII) para uma aplicacao web completa com banco
 * de dados (ATVV). Mantem o dominio original — incluindo o padrao de projeto
 * Builder para construcao de acomodacoes — e adiciona persistencia, camada de
 * servico e interface web.
 */
@SpringBootApplication
public class AtlantisApplication {

    public static void main(String[] args) {
        SpringApplication.run(AtlantisApplication.class, args);
    }
}
