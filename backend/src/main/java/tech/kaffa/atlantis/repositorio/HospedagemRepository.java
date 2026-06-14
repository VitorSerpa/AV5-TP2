package tech.kaffa.atlantis.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import tech.kaffa.atlantis.dominio.modelo.Hospedagem;

public interface HospedagemRepository extends JpaRepository<Hospedagem, Long> {

    /** Hospedagens atualmente ativas (sem data de saida). */
    List<Hospedagem> findByDataSaidaIsNullOrderByDataEntradaDesc();

    /** Todas as hospedagens, mais recentes primeiro. */
    List<Hospedagem> findAllByOrderByDataEntradaDesc();

    /** Hospedagens ativas de um cliente. */
    List<Hospedagem> findByClienteIdAndDataSaidaIsNull(Long clienteId);
}
