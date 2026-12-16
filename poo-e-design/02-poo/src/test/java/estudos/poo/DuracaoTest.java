package estudos.poo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Set;
import org.junit.jupiter.api.Test;

class DuracaoTest {

    @Test
    void horasViramMinutos() {
        assertEquals(120, Duracao.deHoras(2).emMinutos());
    }

    @Test
    void somarDevolveUmNovoObjetoSemAlterarOsOriginais() {
        Duracao trinta = Duracao.deMinutos(30);
        Duracao hora = Duracao.deHoras(1);

        Duracao soma = trinta.somar(hora);

        assertEquals(90, soma.emMinutos());
        assertEquals(30, trinta.emMinutos());
        assertEquals(60, hora.emMinutos());
    }

    @Test
    void duracoesComOsMesmosMinutosSaoIguais() {
        assertEquals(Duracao.deMinutos(60), Duracao.deHoras(1));
        assertEquals(Duracao.deMinutos(60).hashCode(), Duracao.deHoras(1).hashCode());
        assertNotEquals(Duracao.deMinutos(60), Duracao.deMinutos(61));
    }

    @Test
    void conjuntoNaoGuardaDuracoesRepetidas() {
        Set<Duracao> conjunto = Set.of(Duracao.deMinutos(30), Duracao.deHoras(1));
        assertEquals(2, conjunto.size());
        // Set.of lança exceção com elementos repetidos, então isto também testa equals.
        assertThrows(IllegalArgumentException.class,
                () -> Set.of(Duracao.deMinutos(60), Duracao.deHoras(1)));
    }

    @Test
    void toStringFicaLegivel() {
        assertEquals("1h30min", Duracao.deMinutos(90).toString());
        assertEquals("45min", Duracao.deMinutos(45).toString());
        assertEquals("2h", Duracao.deMinutos(120).toString());
    }

    @Test
    void duracaoNegativaLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> Duracao.deMinutos(-1));
    }
}
