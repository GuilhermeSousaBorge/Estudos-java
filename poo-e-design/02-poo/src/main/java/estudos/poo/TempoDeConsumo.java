package estudos.poo;

import java.util.List;

/**
 * EXERCÍCIO 4 (parte 3): switch com pattern matching.
 *
 * Rode só estes testes com: mvn test -Dtest=TempoDeConsumoTest
 */
public final class TempoDeConsumo {

    public static final int MINUTOS_POR_PAGINA = 2;

    private TempoDeConsumo() {
    }

    /**
     * Minutos para consumir o item:
     * - Livro: páginas x MINUTOS_POR_PAGINA;
     * - Video: os próprios minutos;
     * - Podcast: minutos divididos pela velocidade, arredondado para CIMA.
     *   Ex.: 45 min em 2.0x dá 23.
     */
    public static int emMinutos(Item item) {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }

    /** Soma de emMinutos de todos os itens. Lista vazia dá 0. */
    public static int total(List<Item> itens) {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }
}
