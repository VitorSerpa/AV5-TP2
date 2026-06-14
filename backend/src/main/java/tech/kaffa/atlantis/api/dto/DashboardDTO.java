package tech.kaffa.atlantis.api.dto;

import java.util.List;

public record DashboardDTO(
        long totalTitulares,
        long totalClientes,
        long totalAcomodacoes,
        long hospedesAcomodados,
        List<HospedagemDTO> hospedagensAtivas) {
}
