package tech.kaffa.atlantis.repositorio;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import tech.kaffa.atlantis.dominio.enums.NomeAcomodacao;
import tech.kaffa.atlantis.dominio.modelo.Acomodacao;

public interface AcomodacaoRepository extends JpaRepository<Acomodacao, Long> {

    Optional<Acomodacao> findByNome(NomeAcomodacao nome);

    boolean existsByNome(NomeAcomodacao nome);
}
