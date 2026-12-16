package estudos.poo;

/**
 * EXERCÍCIO 4 (parte 2): título nulo ou em branco, ou minutos menor ou igual a 0,
 * lançam IllegalArgumentException.
 */
public record Video(String titulo, int minutos) implements Item {

    public Video {
        // Exercício: valide os campos aqui.
    }
}
