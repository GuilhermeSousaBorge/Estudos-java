package estudos.fundamentos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class EstatisticasTest {

    @Test
    void mediaDeNumerosInteirosPodeTerCasasDecimais() {
        assertEquals(2.5, Estatisticas.media(List.of(1, 2, 3, 4)), 0.0001);
    }

    @Test
    void mediaDeUmSoNumeroEhEleMesmo() {
        assertEquals(7.0, Estatisticas.media(List.of(7)), 0.0001);
    }

    @Test
    void mediaDeListaVaziaLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> Estatisticas.media(List.of()));
    }

    @Test
    void mediaDeListaNulaLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> Estatisticas.media(null));
    }

    @Test
    void maiorFuncionaComNegativos() {
        assertEquals(-1, Estatisticas.maior(List.of(-5, -1, -10)));
    }

    @Test
    void maiorEncontraOValorNoMeioDaLista() {
        assertEquals(8, Estatisticas.maior(List.of(3, 8, -1)));
    }

    @Test
    void maiorDeListaVaziaLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> Estatisticas.maior(List.of()));
    }
}
