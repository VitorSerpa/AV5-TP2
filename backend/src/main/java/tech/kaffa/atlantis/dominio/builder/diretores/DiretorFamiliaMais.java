package tech.kaffa.atlantis.dominio.builder.diretores;

import tech.kaffa.atlantis.dominio.builder.ConstrutorAcomodacao;
import tech.kaffa.atlantis.dominio.builder.Diretor;
import tech.kaffa.atlantis.dominio.enums.NomeAcomodacao;
import tech.kaffa.atlantis.dominio.modelo.Acomodacao;

/** Monta a acomodacao "Familia Mais" (Tabela 1 da ATVIII). */
public class DiretorFamiliaMais extends Diretor<Acomodacao> {

    public DiretorFamiliaMais() {
        this.construtor = new ConstrutorAcomodacao();
    }

    @Override
    public Acomodacao construir() {
        ConstrutorAcomodacao c = (ConstrutorAcomodacao) construtor;
        return c.comNome(NomeAcomodacao.FAMILIA_MAIS)
                .comCamaSolteiro(5)
                .comCamaCasal(1)
                .comSuite(2)
                .comClimatizacao(true)
                .comGaragem(2)
                .construir();
    }
}
