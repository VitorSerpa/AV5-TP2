package tech.kaffa.atlantis.api.dto;

import tech.kaffa.atlantis.dominio.modelo.Endereco;

public record EnderecoDTO(
        Long id,
        String rua,
        String bairro,
        String cidade,
        String estado,
        String pais,
        String codigoPostal) {

    public static EnderecoDTO de(Endereco e) {
        if (e == null) {
            return null;
        }
        return new EnderecoDTO(e.getId(), e.getRua(), e.getBairro(), e.getCidade(),
                e.getEstado(), e.getPais(), e.getCodigoPostal());
    }
}
