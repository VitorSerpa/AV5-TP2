package tech.kaffa.atlantis.dominio.builder;

/**
 * Contrato do padrao de projeto Builder: define a operacao que finaliza a
 * construcao e devolve o objeto montado.
 *
 * @param <T> tipo do objeto produzido
 */
public interface Construtor<T> {

    T construir();
}
