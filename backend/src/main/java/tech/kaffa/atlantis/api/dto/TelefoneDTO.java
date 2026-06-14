package tech.kaffa.atlantis.api.dto;

import tech.kaffa.atlantis.dominio.modelo.Telefone;

public record TelefoneDTO(Long id, String ddd, String numero) {

    public static TelefoneDTO de(Telefone t) {
        return new TelefoneDTO(t.getId(), t.getDdd(), t.getNumero());
    }
}
