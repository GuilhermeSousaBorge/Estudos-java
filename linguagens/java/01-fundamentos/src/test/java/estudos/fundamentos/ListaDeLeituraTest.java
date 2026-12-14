package estudos.fundamentos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ListaDeLeituraTest {

    private ListaDeLeitura lista;

    // Roda antes de cada @Test: cada teste começa com uma lista nova.
    @BeforeEach
    void preparar() {
        lista = new ListaDeLeitura();
        lista.adicionar(new Conteudo("Clean Code", Tipo.LIVRO, 600));
        lista.adicionar(new Conteudo("HTTP em 10 minutos", Tipo.VIDEO, 10));
        lista.adicionar(new Conteudo("Effective Java", Tipo.LIVRO, 720));
    }

    @Test
    void contaOsConteudosAdicionados() {
        assertEquals(3, lista.tamanho());
    }

    @Test
    void naoAceitaTituloRepetidoMesmoComOutraCaixa() {
        assertThrows(IllegalArgumentException.class,
                () -> lista.adicionar(new Conteudo("clean code", Tipo.LIVRO, 100)));
        assertEquals(3, lista.tamanho());
    }

    @Test
    void filtraTitulosPorTipoMantendoAOrdem() {
        assertEquals(List.of("Clean Code", "Effective Java"), lista.titulosPorTipo(Tipo.LIVRO));
    }

    @Test
    void tipoSemConteudosDevolveListaVazia() {
        assertTrue(lista.titulosPorTipo(Tipo.CURSO).isEmpty());
    }

    @Test
    void somaOTempoTotal() {
        assertEquals(1330, lista.tempoTotalEmMinutos());
    }

    @Test
    void listaNovaTemTempoZero() {
        assertEquals(0, new ListaDeLeitura().tempoTotalEmMinutos());
    }

    @Test
    void buscaPorTituloIgnorandoCaixa() {
        assertEquals(Optional.of(new Conteudo("Effective Java", Tipo.LIVRO, 720)),
                lista.buscarPorTitulo("effective JAVA"));
    }

    @Test
    void buscaSemResultadoDevolveVazio() {
        assertEquals(Optional.empty(), lista.buscarPorTitulo("Inexistente"));
    }
}
