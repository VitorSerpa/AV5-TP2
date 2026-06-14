package tech.kaffa.atlantis.dominio.builder.diretores;

import tech.kaffa.atlantis.dominio.builder.ConstrutorAcomodacao;
import tech.kaffa.atlantis.dominio.builder.Diretor;
import tech.kaffa.atlantis.dominio.enums.NomeAcomodacao;
import tech.kaffa.atlantis.dominio.modelo.Acomodacao;

/** Monta a acomodacao "Casal Simples" (Tabela 1 da ATVIII). */
public class DiretorCasalSimples extends Diretor<Acomodacao> {

    public DiretorCasalSimples() {
        this.construtor = new ConstrutorAcomodacao();
    }

    @Override
    public Acomodacao construir() {
        ConstrutorAcomodacao c = (ConstrutorAcomodacao) construtor;
        return c.comNome(NomeAcomodacao.CASAL_SIMPLES)
                .comCamaSolteiro(0)
                .comCamaCasal(1)
                .comSuite(1)
                .comClimatizacao(true)
                .comGaragem(1)
                .construir();
    }
}
