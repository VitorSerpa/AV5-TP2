package tech.kaffa.atlantis.web.form;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotNull;

/** Dados para registrar uma hospedagem (check-in). */
public class HospedagemForm {

    @NotNull(message = "Selecione o cliente")
    private Long clienteId;

    @NotNull(message = "Selecione a acomodacao")
    private Long acomodacaoId;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dataEntrada;

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Long getAcomodacaoId() {
        return acomodacaoId;
    }

    public void setAcomodacaoId(Long acomodacaoId) {
        this.acomodacaoId = acomodacaoId;
    }

    public LocalDate getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(LocalDate dataEntrada) {
        this.dataEntrada = dataEntrada;
    }
}
