package tech.kaffa.atlantis.web.form;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import tech.kaffa.atlantis.dominio.enums.TipoDocumento;

/** Dados para anexar um documento a um cliente. */
public class DocumentoForm {

    // Definido pela URL na API REST (ou por campo oculto no formulario Thymeleaf).
    private Long clienteId;

    @NotBlank(message = "Informe o numero do documento")
    private String numero;

    @NotNull(message = "Selecione o tipo")
    private TipoDocumento tipo;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dataExpedicao;

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public TipoDocumento getTipo() {
        return tipo;
    }

    public void setTipo(TipoDocumento tipo) {
        this.tipo = tipo;
    }

    public LocalDate getDataExpedicao() {
        return dataExpedicao;
    }

    public void setDataExpedicao(LocalDate dataExpedicao) {
        this.dataExpedicao = dataExpedicao;
    }
}
