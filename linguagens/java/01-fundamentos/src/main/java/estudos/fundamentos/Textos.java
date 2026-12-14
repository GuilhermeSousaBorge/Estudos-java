package estudos.fundamentos;

/**
 * EXERCÍCIO 1: Strings e laços.
 *
 * Conceitos: seções 4 e 5 do CONCEITOS.md.
 * Rode só estes testes com: mvn test -Dtest=TextosTest
 */
public final class Textos {

    private Textos() {
    }

    /**
     * Devolve o texto de trás para frente. Ex.: "java" vira "avaj".
     * Texto nulo deve lançar IllegalArgumentException.
     */
    public static String inverter(String texto) {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }

    /**
     * Diz se o texto é um palíndromo, ignorando maiúsculas/minúsculas,
     * espaços e pontuação. Ex.: "A base do teto desaba!" é palíndromo.
     * Considere só letras sem acento e dígitos (acentos ficam como desafio extra).
     * Texto nulo deve lançar IllegalArgumentException.
     */
    public static boolean ehPalindromo(String texto) {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }
}
