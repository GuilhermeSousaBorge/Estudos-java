package estudos.fundamentos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class ContadorDePalavrasTest {

    @Test
    void contaPalavrasIgnorandoMaiusculasEPontuacao() {
        Map<String, Integer> esperado = Map.of("java", 2, "é", 1, "bom", 1);
        assertEquals(esperado, ContadorDePalavras.contar("Java é bom. java!"));
    }

    @Test
    void variosEspacosSeguidosNaoViramPalavras() {
        assertEquals(Map.of("oi", 2), ContadorDePalavras.contar("  oi    oi  "));
    }

    @Test
    void textoEmBrancoDevolveMapaVazio() {
        assertTrue(ContadorDePalavras.contar("   ").isEmpty());
    }

    @Test
    void textoNuloDevolveMapaVazio() {
        assertTrue(ContadorDePalavras.contar(null).isEmpty());
    }

    @Test
    void encontraAPalavraMaisFrequente() {
        assertEquals(Optional.of("api"),
                ContadorDePalavras.maisFrequente("api rest, api java, api"));
    }

    @Test
    void semPalavrasNaoHaMaisFrequente() {
        assertEquals(Optional.empty(), ContadorDePalavras.maisFrequente(""));
    }
}
