package tech.kaffa.atlantis.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import tech.kaffa.atlantis.dominio.modelo.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    /** Apenas titulares (clientes sem titular associado). */
    List<Cliente> findByTitularIsNullOrderByNomeAsc();

    /** Dependentes de um determinado titular. */
    List<Cliente> findByTitularIdOrderByNomeAsc(Long titularId);
}
