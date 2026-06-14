package tech.kaffa.atlantis.dominio.enums;

/**
 * Tipos de acomodacao oferecidos pelo Atlantis, conforme a Tabela 1 da ATVIII.
 * O rotulo descreve a acomodacao para exibicao na interface.
 */
public enum NomeAcomodacao {

    SOLTEIRO_SIMPLES("Acomodacao simples para solteiro(a)"),
    SOLTEIRO_MAIS("Acomodacao com garagem para solteiro(a)"),
    CASAL_SIMPLES("Acomodacao simples para casal"),
    FAMILIA_SIMPLES("Acomodacao para familia com ate duas criancas"),
    FAMILIA_MAIS("Acomodacao para familia com ate cinco criancas"),
    FAMILIA_SUPER("Acomodacao para ate duas familias, casal e tres criancas cada");

    private final String descricao;

    NomeAcomodacao(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
