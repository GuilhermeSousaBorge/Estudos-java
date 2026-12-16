package estudos.poo;

/**
 * EXERCÍCIO 2: Objeto de valor, equals e hashCode.
 *
 * Representa o ISBN-13 de um livro. "978-0-13-468599-1" e "9780134685991"
 * são o MESMO ISBN, então dois objetos criados com esses textos devem ser iguais
 * (equals) e não podem aparecer duas vezes num HashSet.
 *
 * Siga o modelo da classe Duracao (exemplo resolvido).
 * Conceitos: seções 3 a 5 do CONCEITOS.md.
 * Rode só estes testes com: mvn test -Dtest=IsbnTest
 */
public final class Isbn {

    // Declare o atributo que guarda só os 13 dígitos.

    private Isbn() {
        // Ajuste este construtor: ele deve receber os dígitos já limpos e guardá-los.
    }

    /**
     * Cria um Isbn a partir de um texto. Hífens e espaços são ignorados.
     * Texto nulo, ou que não fique com exatamente 13 dígitos depois da limpeza,
     * deve lançar IllegalArgumentException.
     */
    public static Isbn de(String texto) {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }

    /** Só os 13 dígitos, sem hífens. Ex.: "9780134685991". */
    public String valor() {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }

    // Exercício: sobrescreva equals, hashCode e toString (toString devolve o mesmo que valor()).
}
