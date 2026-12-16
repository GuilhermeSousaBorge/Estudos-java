package estudos.poo;

/**
 * EXERCÍCIO 3 (parte 2): aceita só conteúdos de um tipo.
 */
public class PorTipo implements Filtro {

    public PorTipo(Tipo tipo) {
        // Guarde o tipo num atributo. Tipo nulo deve lançar NullPointerException.
    }

    @Override
    public boolean aceita(Conteudo conteudo) {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }
}
