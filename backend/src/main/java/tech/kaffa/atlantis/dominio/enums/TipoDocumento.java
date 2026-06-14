package tech.kaffa.atlantis.dominio.enums;

/**
 * Tipos de documento aceitos no cadastro de clientes.
 */
public enum TipoDocumento {

    CPF("Cadastro de Pessoa Fisica"),
    RG("Registro Geral"),
    PASSAPORTE("Passaporte");

    private final String descricao;

    TipoDocumento(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
