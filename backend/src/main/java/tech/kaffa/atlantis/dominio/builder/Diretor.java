package tech.kaffa.atlantis.dominio.builder;

/**
 * Diretor do padrao de projeto Builder. Conhece a "receita" para montar um
 * objeto de um determinado tipo, delegando a montagem ao {@link Construtor}.
 *
 * @param <T> tipo do objeto produzido
 */
public abstract class Diretor<T> {

    protected Construtor<T> construtor;

    public abstract T construir();
}
