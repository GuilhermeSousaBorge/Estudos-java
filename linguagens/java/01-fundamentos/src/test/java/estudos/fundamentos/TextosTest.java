package estudos.fundamentos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TextosTest {

    @Test
    void inverteUmaPalavra() {
        assertEquals("avaj", Textos.inverter("java"));
    }

    @Test
    void inverterTextoVazioDevolveVazio() {
        assertEquals("", Textos.inverter(""));
    }

    @Test
    void inverterNuloLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> Textos.inverter(null));
    }

    @Test
    void palavraSimplesEhPalindromo() {
        assertTrue(Textos.ehPalindromo("arara"));
    }

    @Test
    void ignoraMaiusculasEspacosEPontuacao() {
        assertTrue(Textos.ehPalindromo("A base do teto desaba!"));
    }

    @Test
    void palavraComumNaoEhPalindromo() {
        assertFalse(Textos.ehPalindromo("java"));
    }

    @Test
    void textoVazioEhPalindromo() {
        assertTrue(Textos.ehPalindromo(""));
    }

    @Test
    void palindromoNuloLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> Textos.ehPalindromo(null));
    }
}
