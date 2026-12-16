package estudos.poo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProgressoTest {

    @Test
    void comecaNaPaginaZero() {
        Progresso progresso = new Progresso(200);
        assertEquals(0, progresso.paginaAtual());
        assertEquals(200, progresso.totalDePaginas());
        assertEquals(0, progresso.percentual());
        assertFalse(progresso.concluido());
    }

    @Test
    void totalInvalidoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> new Progresso(0));
        assertThrows(IllegalArgumentException.class, () -> new Progresso(-10));
    }

    @Test
    void avancarSomaAsPaginas() {
        Progresso progresso = new Progresso(200);
        progresso.avancar(30);
        progresso.avancar(20);
        assertEquals(50, progresso.paginaAtual());
        assertEquals(25, progresso.percentual());
    }

    @Test
    void percentualArredondaParaBaixo() {
        Progresso progresso = new Progresso(3);
        progresso.avancar(1);
        assertEquals(33, progresso.percentual());
    }

    @Test
    void avancarAlemDoTotalParaNoTotal() {
        Progresso progresso = new Progresso(100);
        progresso.avancar(90);
        progresso.avancar(50);
        assertEquals(100, progresso.paginaAtual());
        assertEquals(100, progresso.percentual());
        assertTrue(progresso.concluido());
    }

    @Test
    void avancarZeroOuNegativoLancaExcecaoENaoMudaOEstado() {
        Progresso progresso = new Progresso(100);
        progresso.avancar(10);

        assertThrows(IllegalArgumentException.class, () -> progresso.avancar(0));
        assertThrows(IllegalArgumentException.class, () -> progresso.avancar(-5));
        assertEquals(10, progresso.paginaAtual());
    }
}
