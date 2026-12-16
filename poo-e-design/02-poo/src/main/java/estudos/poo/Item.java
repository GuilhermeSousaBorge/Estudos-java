package estudos.poo;

/**
 * EXERCÍCIO 4 (parte 1): sealed interface.
 *
 * "sealed ... permits" fecha a lista de tipos que podem implementar Item.
 * O compilador sabe que só existem Livro, Video e Podcast, e isso permite
 * um switch sem "default" em TempoDeConsumo.
 *
 * Conceitos: seções 9 a 11 do CONCEITOS.md.
 */
public sealed interface Item permits Livro, Video, Podcast {

    String titulo();
}
