package tech.kaffa.atlantis.dominio.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import tech.kaffa.atlantis.dominio.enums.NomeAcomodacao;

/**
 * Acomodacao do hotel/resort. E o "produto" do padrao de projeto Builder:
 * suas instancias sao montadas por {@code ConstrutorAcomodacao} sob orientacao
 * de uma classe Diretora. Tambem e uma entidade JPA, persistida na tabela
 * {@code acomodacoes}.
 */
@Entity
@Table(name = "acomodacoes")
public class Acomodacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true)
    private NomeAcomodacao nome;

    @Column(nullable = false)
    private int camaSolteiro;

    @Column(nullable = false)
    private int camaCasal;

    @Column(nullable = false)
    private int suite;

    @Column(nullable = false)
    private boolean climatizacao;

    @Column(nullable = false)
    private int garagem;

    /** Construtor exigido pelo JPA. */
    protected Acomodacao() {
    }

    public Acomodacao(NomeAcomodacao nome, int camaSolteiro, int camaCasal,
                      int suite, boolean climatizacao, int garagem) {
        this.nome = nome;
        this.camaSolteiro = camaSolteiro;
        this.camaCasal = camaCasal;
        this.suite = suite;
        this.climatizacao = climatizacao;
        this.garagem = garagem;
    }

    public Long getId() {
        return id;
    }

    public NomeAcomodacao getNome() {
        return nome;
    }

    public int getCamaSolteiro() {
        return camaSolteiro;
    }

    public int getCamaCasal() {
        return camaCasal;
    }

    public int getSuite() {
        return suite;
    }

    public boolean isClimatizacao() {
        return climatizacao;
    }

    public int getGaragem() {
        return garagem;
    }
}
