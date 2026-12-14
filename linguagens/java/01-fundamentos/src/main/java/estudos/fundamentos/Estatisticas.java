package estudos.fundamentos;

import java.util.List;

/**
 * EXERCÍCIO 2: Listas e exceções.
 *
 * Conceitos: seções 3, 7 e 12 do CONCEITOS.md.
 * Rode só estes testes com: mvn test -Dtest=EstatisticasTest
 */
public final class Estatisticas {

    private Estatisticas() {
    }

    /**
     * Média aritmética dos números. Ex.: [1, 2, 3, 4] dá 2.5.
     * Lista nula ou vazia deve lançar IllegalArgumentException.
     */
    public static double media(List<Integer> numeros) {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }

    /**
     * Maior número da lista. Ex.: [3, -1, 8] dá 8.
     * Lista nula ou vazia deve lançar IllegalArgumentException.
     */
    public static int maior(List<Integer> numeros) {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }
}
