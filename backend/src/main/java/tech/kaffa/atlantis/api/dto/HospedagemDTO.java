package tech.kaffa.atlantis.api.dto;

import java.time.LocalDate;

import tech.kaffa.atlantis.dominio.modelo.Hospedagem;

public record HospedagemDTO(
        Long id,
        Long clienteId,
        String clienteNome,
        Long acomodacaoId,
        String acomodacaoNome,
        String acomodacaoDescricao,
        LocalDate dataEntrada,
        LocalDate dataSaida,
        boolean ativa) {

    public static HospedagemDTO de(Hospedagem h) {
        return new HospedagemDTO(
                h.getId(),
                h.getCliente().getId(),
                h.getCliente().getNome(),
                h.getAcomodacao().getId(),
                h.getAcomodacao().getNome().name(),
                h.getAcomodacao().getNome().getDescricao(),
                h.getDataEntrada(),
                h.getDataSaida(),
                h.isAtiva());
    }
}
