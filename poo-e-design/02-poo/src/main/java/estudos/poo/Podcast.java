package estudos.poo;

/**
 * EXERCÍCIO 4 (parte 2): título nulo ou em branco, minutos menor ou igual a 0,
 * ou velocidade menor ou igual a 0, lançam IllegalArgumentException.
 * A velocidade é a de reprodução: 1.0 é normal, 1.5 é uma vez e meia mais rápido.
 */
public record Podcast(String titulo, int minutos, double velocidade) implements Item {

    public Podcast {
        // Exercício: valide os campos aqui.
    }
}
