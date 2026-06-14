package tech.kaffa.atlantis.dominio.builder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import tech.kaffa.atlantis.dominio.builder.diretores.DiretorCasalSimples;
import tech.kaffa.atlantis.dominio.builder.diretores.DiretorFamiliaMais;
import tech.kaffa.atlantis.dominio.builder.diretores.DiretorFamiliaSimples;
import tech.kaffa.atlantis.dominio.builder.diretores.DiretorFamiliaSuper;
import tech.kaffa.atlantis.dominio.builder.diretores.DiretorSolteiroMais;
import tech.kaffa.atlantis.dominio.builder.diretores.DiretorSolteiroSimples;
import tech.kaffa.atlantis.dominio.enums.NomeAcomodacao;
import tech.kaffa.atlantis.dominio.modelo.Acomodacao;

/**
 * Verifica que cada classe Diretora monta a acomodacao exatamente conforme a
 * Tabela 1 da ATVIII (padrao de projeto Builder).
 */
class DiretoresAcomodacaoTest {

    @Test
    void solteiroSimples() {
        Acomodacao a = new DiretorSolteiroSimples().construir();
        assertEquals(NomeAcomodacao.SOLTEIRO_SIMPLES, a.getNome());
        assertAcomodacao(a, 1, 0, 1, 0);
    }

    @Test
    void solteiroMais() {
        Acomodacao a = new DiretorSolteiroMais().construir();
        assertEquals(NomeAcomodacao.SOLTEIRO_MAIS, a.getNome());
        assertAcomodacao(a, 0, 1, 1, 1);
    }

    @Test
    void casalSimples() {
        Acomodacao a = new DiretorCasalSimples().construir();
        assertEquals(NomeAcomodacao.CASAL_SIMPLES, a.getNome());
        assertAcomodacao(a, 0, 1, 1, 1);
    }

    @Test
    void familiaSimples() {
        Acomodacao a = new DiretorFamiliaSimples().construir();
        assertEquals(NomeAcomodacao.FAMILIA_SIMPLES, a.getNome());
        assertAcomodacao(a, 2, 1, 1, 1);
    }

    @Test
    void familiaMais() {
        Acomodacao a = new DiretorFamiliaMais().construir();
        assertEquals(NomeAcomodacao.FAMILIA_MAIS, a.getNome());
        assertAcomodacao(a, 5, 1, 2, 2);
    }

    @Test
    void familiaSuper() {
        Acomodacao a = new DiretorFamiliaSuper().construir();
        assertEquals(NomeAcomodacao.FAMILIA_SUPER, a.getNome());
        assertAcomodacao(a, 6, 2, 3, 2);
    }

    private void assertAcomodacao(Acomodacao a, int camaSolteiro, int camaCasal, int suite, int garagem) {
        assertEquals(camaSolteiro, a.getCamaSolteiro(), "cama solteiro");
        assertEquals(camaCasal, a.getCamaCasal(), "cama casal");
        assertEquals(suite, a.getSuite(), "suite");
        assertEquals(garagem, a.getGaragem(), "garagem");
        assertTrue(a.isClimatizacao(), "climatizacao");
    }
}
