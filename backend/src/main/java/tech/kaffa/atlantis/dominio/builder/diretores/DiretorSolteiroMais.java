package tech.kaffa.atlantis.dominio.builder.diretores;

import tech.kaffa.atlantis.dominio.builder.ConstrutorAcomodacao;
import tech.kaffa.atlantis.dominio.builder.Diretor;
import tech.kaffa.atlantis.dominio.enums.NomeAcomodacao;
import tech.kaffa.atlantis.dominio.modelo.Acomodacao;

/** Monta a acomodacao "Solteiro Mais" (Tabela 1 da ATVIII). */
public class DiretorSolteiroMais extends Diretor<Acomodacao> {

    public DiretorSolteiroMais() {
        this.construtor = new ConstrutorAcomodacao();
    }

    @Override
    public Acomodacao construir() {
        ConstrutorAcomodacao c = (ConstrutorAcomodacao) construtor;
        return c.comNome(NomeAcomodacao.SOLTEIRO_MAIS)
                .comCamaSolteiro(0)
                .comCamaCasal(1)
                .comSuite(1)
                .comClimatizacao(true)
                .comGaragem(1)
                .construir();
    }
}
