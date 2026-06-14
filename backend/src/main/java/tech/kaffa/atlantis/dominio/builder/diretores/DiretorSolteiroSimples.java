package tech.kaffa.atlantis.dominio.builder.diretores;

import tech.kaffa.atlantis.dominio.builder.ConstrutorAcomodacao;
import tech.kaffa.atlantis.dominio.builder.Diretor;
import tech.kaffa.atlantis.dominio.enums.NomeAcomodacao;
import tech.kaffa.atlantis.dominio.modelo.Acomodacao;

/** Monta a acomodacao "Solteiro Simples" (Tabela 1 da ATVIII). */
public class DiretorSolteiroSimples extends Diretor<Acomodacao> {

    public DiretorSolteiroSimples() {
        this.construtor = new ConstrutorAcomodacao();
    }

    @Override
    public Acomodacao construir() {
        ConstrutorAcomodacao c = (ConstrutorAcomodacao) construtor;
        return c.comNome(NomeAcomodacao.SOLTEIRO_SIMPLES)
                .comCamaSolteiro(1)
                .comCamaCasal(0)
                .comSuite(1)
                .comClimatizacao(true)
                .comGaragem(0)
                .construir();
    }
}
