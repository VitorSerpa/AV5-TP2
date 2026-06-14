package tech.kaffa.atlantis.dominio.builder.diretores;

import tech.kaffa.atlantis.dominio.builder.ConstrutorAcomodacao;
import tech.kaffa.atlantis.dominio.builder.Diretor;
import tech.kaffa.atlantis.dominio.enums.NomeAcomodacao;
import tech.kaffa.atlantis.dominio.modelo.Acomodacao;

/** Monta a acomodacao "Familia Simples" (Tabela 1 da ATVIII). */
public class DiretorFamiliaSimples extends Diretor<Acomodacao> {

    public DiretorFamiliaSimples() {
        this.construtor = new ConstrutorAcomodacao();
    }

    @Override
    public Acomodacao construir() {
        ConstrutorAcomodacao c = (ConstrutorAcomodacao) construtor;
        return c.comNome(NomeAcomodacao.FAMILIA_SIMPLES)
                .comCamaSolteiro(2)
                .comCamaCasal(1)
                .comSuite(1)
                .comClimatizacao(true)
                .comGaragem(1)
                .construir();
    }
}
