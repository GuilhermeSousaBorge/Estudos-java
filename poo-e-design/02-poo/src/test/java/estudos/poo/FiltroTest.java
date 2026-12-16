package estudos.poo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FiltroTest {

    private static final Conteudo LIVRO_LONGO = new Conteudo("Clean Code", Tipo.LIVRO, 600);
    private static final Conteudo VIDEO_CURTO = new Conteudo("HTTP em 10 minutos", Tipo.VIDEO, 10);
    private static final Conteudo ARTIGO_CURTO = new Conteudo("O que é REST", Tipo.ARTIGO, 15);
    private static final Conteudo VIDEO_LONGO = new Conteudo("Spring Boot do zero", Tipo.VIDEO, 90);

    private Catalogo catalogo;

    @BeforeEach
    void preparar() {
        catalogo = new Catalogo();
        catalogo.adicionar(LIVRO_LONGO);
        catalogo.adicionar(VIDEO_CURTO);
        catalogo.adicionar(ARTIGO_CURTO);
        catalogo.adicionar(VIDEO_LONGO);
    }

    @Test
    void porTipoAceitaSoOTipoPedido() {
        Filtro videos = new PorTipo(Tipo.VIDEO);
        assertTrue(videos.aceita(VIDEO_CURTO));
        assertFalse(videos.aceita(LIVRO_LONGO));
    }

    @Test
    void duracaoMaximaIncluiOLimite() {
        Filtro ate15 = new DuracaoMaxima(15);
        assertTrue(ate15.aceita(ARTIGO_CURTO));
        assertTrue(ate15.aceita(VIDEO_CURTO));
        assertFalse(ate15.aceita(VIDEO_LONGO));
    }

    @Test
    void argumentosInvalidosLancamExcecao() {
        assertThrows(NullPointerException.class, () -> new PorTipo(null));
        assertThrows(IllegalArgumentException.class, () -> new DuracaoMaxima(-1));
    }

    @Test
    void catalogoFiltraMantendoAOrdem() {
        assertEquals(List.of(VIDEO_CURTO, VIDEO_LONGO), catalogo.filtrar(new PorTipo(Tipo.VIDEO)));
    }

    @Test
    void catalogoAceitaLambdaComoFiltro() {
        List<Conteudo> comSpring = catalogo.filtrar(c -> c.titulo().contains("Spring"));
        assertEquals(List.of(VIDEO_LONGO), comSpring);
    }

    @Test
    void filtroSemResultadoDevolveListaVazia() {
        assertTrue(catalogo.filtrar(new PorTipo(Tipo.CURSO)).isEmpty());
    }

    @Test
    void eCombinaDoisFiltros() {
        Filtro videosCurtos = new PorTipo(Tipo.VIDEO).e(new DuracaoMaxima(15));
        assertEquals(List.of(VIDEO_CURTO), catalogo.filtrar(videosCurtos));
    }

    @Test
    void negarInverteOFiltro() {
        Filtro naoVideos = new PorTipo(Tipo.VIDEO).negar();
        assertEquals(List.of(LIVRO_LONGO, ARTIGO_CURTO), catalogo.filtrar(naoVideos));
    }

    @Test
    void combinacoesPodemSerEncadeadas() {
        Filtro curtosQueNaoSaoVideo = new DuracaoMaxima(15).e(new PorTipo(Tipo.VIDEO).negar());
        assertEquals(List.of(ARTIGO_CURTO), catalogo.filtrar(curtosQueNaoSaoVideo));
    }

    @Test
    void eComNuloLancaExcecao() {
        assertThrows(NullPointerException.class, () -> new PorTipo(Tipo.VIDEO).e(null));
    }
}
