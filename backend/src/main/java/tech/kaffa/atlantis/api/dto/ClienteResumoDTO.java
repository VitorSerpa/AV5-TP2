package tech.kaffa.atlantis.api.dto;

import java.time.LocalDate;

import tech.kaffa.atlantis.dominio.modelo.Cliente;

/** Versao enxuta de um cliente, para listagens. */
public record ClienteResumoDTO(
        Long id,
        String nome,
        String nomeSocial,
        LocalDate dataNascimento,
        boolean titular,
        int quantidadeDependentes) {

    public static ClienteResumoDTO de(Cliente c) {
        return new ClienteResumoDTO(
                c.getId(),
                c.getNome(),
                c.getNomeSocial(),
                c.getDataNascimento(),
                c.isTitular(),
                c.getDependentes().size());
    }
}
