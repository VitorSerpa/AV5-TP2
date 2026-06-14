package tech.kaffa.atlantis.web.form;

import jakarta.validation.constraints.NotBlank;

/** Dados para anexar um telefone a um cliente. */
public class TelefoneForm {

    // Definido pela URL na API REST (ou por campo oculto no formulario Thymeleaf).
    private Long clienteId;

    @NotBlank(message = "Informe o DDD")
    private String ddd;

    @NotBlank(message = "Informe o numero")
    private String numero;

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public String getDdd() {
        return ddd;
    }

    public void setDdd(String ddd) {
        this.ddd = ddd;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }
}
