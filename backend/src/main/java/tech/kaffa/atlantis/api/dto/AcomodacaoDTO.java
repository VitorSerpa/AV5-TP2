package tech.kaffa.atlantis.api.dto;

import tech.kaffa.atlantis.dominio.modelo.Acomodacao;

public record AcomodacaoDTO(
        Long id,
        String nome,
        String descricao,
        int camaSolteiro,
        int camaCasal,
        int suite,
        boolean climatizacao,
        int garagem) {

    public static AcomodacaoDTO de(Acomodacao a) {
        return new AcomodacaoDTO(
                a.getId(),
                a.getNome().name(),
                a.getNome().getDescricao(),
                a.getCamaSolteiro(),
                a.getCamaCasal(),
                a.getSuite(),
                a.isClimatizacao(),
                a.getGaragem());
    }
}
