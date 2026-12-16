package estudos.poo;

/**
 * EXERCÍCIO 3 (parte 1): Interfaces, polimorfismo e composição.
 *
 * Um Filtro decide se aceita ou não um conteúdo. Qualquer classe que implemente
 * esta interface pode ser usada no Catalogo, e como ela tem um único método
 * abstrato, também dá para criar um Filtro com lambda:
 *
 *     Filtro curtos = c -> c.minutos() <= 15;
 *
 * Conceitos: seções 6 a 8 do CONCEITOS.md.
 * Rode só estes testes com: mvn test -Dtest=FiltroTest
 */
@FunctionalInterface
public interface Filtro {

    boolean aceita(Conteudo conteudo);

    /**
     * Novo filtro que só aceita quando ESTE filtro E o outro aceitam.
     * Outro nulo deve lançar NullPointerException (Objects.requireNonNull ajuda).
     */
    default Filtro e(Filtro outro) {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }

    /** Novo filtro que aceita exatamente o que este rejeita. */
    default Filtro negar() {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }
}
