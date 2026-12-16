package estudos.poo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class TempoDeConsumoTest {

    @Test
    void livroUsaMinutosPorPagina() {
        assertEquals(200, TempoDeConsumo.emMinutos(new Livro("Effective Java", 100)));
    }

    @Test
    void videoUsaOsPropriosMinutos() {
        assertEquals(12, TempoDeConsumo.emMinutos(new Video("Records em Java", 12)));
    }

    @Test
    void podcastDivideAVelocidade() {
        assertEquals(40, TempoDeConsumo.emMinutos(new Podcast("Hipsters", 60, 1.5)));
    }

    @Test
    void podcastArredondaParaCima() {
        assertEquals(23, TempoDeConsumo.emMinutos(new Podcast("Hipsters", 45, 2.0)));
    }

    @Test
    void totalSomaItensDeTiposDiferentes() {
        List<Item> itens = List.of(
                new Livro("Effective Java", 100),
                new Video("Records em Java", 12),
                new Podcast("Hipsters", 60, 1.5));
        assertEquals(252, TempoDeConsumo.total(itens));
    }

    @Test
    void totalDeListaVaziaEhZero() {
        assertEquals(0, TempoDeConsumo.total(List.of()));
    }

    @Test
    void livroInvalidoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> new Livro(" ", 100));
        assertThrows(IllegalArgumentException.class, () -> new Livro(null, 100));
        assertThrows(IllegalArgumentException.class, () -> new Livro("Effective Java", 0));
    }

    @Test
    void videoInvalidoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> new Video("", 10));
        assertThrows(IllegalArgumentException.class, () -> new Video("Records em Java", -1));
    }

    @Test
    void podcastInvalidoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> new Podcast("Hipsters", 0, 1.0));
        assertThrows(IllegalArgumentException.class, () -> new Podcast("Hipsters", 30, 0));
    }

    @Test
    void itemExpoeOTituloPelaInterface() {
        Item item = new Podcast("Hipsters", 60, 1.0);
        assertEquals("Hipsters", item.titulo());
    }
}
