package tech.kaffa.atlantis.dominio.builder.diretores;

import tech.kaffa.atlantis.dominio.builder.ConstrutorAcomodacao;
import tech.kaffa.atlantis.dominio.builder.Diretor;
import tech.kaffa.atlantis.dominio.enums.NomeAcomodacao;
import tech.kaffa.atlantis.dominio.modelo.Acomodacao;

/** Monta a acomodacao "Familia Super" (Tabela 1 da ATVIII). */
public class DiretorFamiliaSuper extends Diretor<Acomodacao> {

    public DiretorFamiliaSuper() {
        this.construtor = new ConstrutorAcomodacao();
    }

    @Override
    public Acomodacao construir() {
        ConstrutorAcomodacao c = (ConstrutorAcomodacao) construtor;
        return c.comNome(NomeAcomodacao.FAMILIA_SUPER)
                .comCamaSolteiro(6)
                .comCamaCasal(2)
                .comSuite(3)
                .comClimatizacao(true)
                .comGaragem(2)
                .construir();
    }
}
