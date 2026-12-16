package estudos.poo;

/**
 * EXERCÍCIO 4 (parte 2): construtor compacto de record.
 * Título nulo ou em branco, ou páginas menor ou igual a 0, lançam IllegalArgumentException.
 */
public record Livro(String titulo, int paginas) implements Item {

    public Livro {
        // Exercício: valide os campos aqui (construtor compacto).
    }
}
