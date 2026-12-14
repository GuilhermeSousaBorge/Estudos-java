package estudos.fundamentos;

/**
 * Um conteúdo de estudo. Usado no exercício 4.
 *
 * Desafio extra: adicione um construtor compacto que rejeite título em branco
 * e minutos negativos (pesquise "record compact constructor").
 */
public record Conteudo(String titulo, Tipo tipo, int minutos) {
}
