package tech.kaffa.atlantis.dominio.modelo;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Controle de hospedagem: registra qual cliente esta (ou esteve) hospedado em
 * qual acomodacao. Uma hospedagem com {@code dataSaida == null} representa um
 * hospede atualmente acomodado (check-in ativo).
 */
@Entity
@Table(name = "hospedagens")
public class Hospedagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @ManyToOne(optional = false)
    @JoinColumn(name = "acomodacao_id")
    private Acomodacao acomodacao;

    private LocalDate dataEntrada;

    private LocalDate dataSaida;

    protected Hospedagem() {
    }

    public Hospedagem(Cliente cliente, Acomodacao acomodacao, LocalDate dataEntrada) {
        this.cliente = cliente;
        this.acomodacao = acomodacao;
        this.dataEntrada = dataEntrada;
    }

    /** Encerra a hospedagem (check-out) na data informada. */
    public void encerrar(LocalDate dataSaida) {
        this.dataSaida = dataSaida;
    }

    public boolean isAtiva() {
        return dataSaida == null;
    }

    public Long getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Acomodacao getAcomodacao() {
        return acomodacao;
    }

    public LocalDate getDataEntrada() {
        return dataEntrada;
    }

    public LocalDate getDataSaida() {
        return dataSaida;
    }
}
