package tech.kaffa.atlantis.dominio.builder;

import tech.kaffa.atlantis.dominio.enums.NomeAcomodacao;
import tech.kaffa.atlantis.dominio.modelo.Acomodacao;

/**
 * Construtor concreto do padrao Builder. Recebe a configuracao da acomodacao
 * passo a passo (via setters encadeaveis) e a materializa em {@link Acomodacao}
 * ao chamar {@link #construir()}.
 */
public class ConstrutorAcomodacao implements Construtor<Acomodacao> {

    private NomeAcomodacao nome = NomeAcomodacao.SOLTEIRO_SIMPLES;
    private int camaSolteiro = 0;
    private int camaCasal = 0;
    private int suite = 0;
    private boolean climatizacao = false;
    private int garagem = 0;

    public ConstrutorAcomodacao comNome(NomeAcomodacao nome) {
        this.nome = nome;
        return this;
    }

    public ConstrutorAcomodacao comCamaSolteiro(int camaSolteiro) {
        this.camaSolteiro = camaSolteiro;
        return this;
    }

    public ConstrutorAcomodacao comCamaCasal(int camaCasal) {
        this.camaCasal = camaCasal;
        return this;
    }

    public ConstrutorAcomodacao comSuite(int suite) {
        this.suite = suite;
        return this;
    }

    public ConstrutorAcomodacao comClimatizacao(boolean climatizacao) {
        this.climatizacao = climatizacao;
        return this;
    }

    public ConstrutorAcomodacao comGaragem(int garagem) {
        this.garagem = garagem;
        return this;
    }

    @Override
    public Acomodacao construir() {
        return new Acomodacao(nome, camaSolteiro, camaCasal, suite, climatizacao, garagem);
    }
}
