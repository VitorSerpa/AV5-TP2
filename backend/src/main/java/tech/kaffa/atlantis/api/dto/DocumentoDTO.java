package tech.kaffa.atlantis.api.dto;

import java.time.LocalDate;

import tech.kaffa.atlantis.dominio.modelo.Documento;

public record DocumentoDTO(
        Long id,
        String numero,
        String tipo,
        String tipoDescricao,
        LocalDate dataExpedicao) {

    public static DocumentoDTO de(Documento d) {
        return new DocumentoDTO(d.getId(), d.getNumero(), d.getTipo().name(),
                d.getTipo().getDescricao(), d.getDataExpedicao());
    }
}
