package estudos.fundamentos;

import java.util.Map;
import java.util.Optional;

/**
 * EXERCÍCIO 3: Map e Optional.
 *
 * Conceitos: seções 4, 7 e 11 do CONCEITOS.md.
 * Rode só estes testes com: mvn test -Dtest=ContadorDePalavrasTest
 */
public final class ContadorDePalavras {

    private ContadorDePalavras() {
    }

    /**
     * Conta quantas vezes cada palavra aparece no texto.
     * Palavras são comparadas em minúsculas e a pontuação é ignorada.
     * Ex.: "Java é bom. java!" dá {java=2, é=1, bom=1}.
     * Texto nulo ou só com espaços devolve um mapa vazio.
     */
    public static Map<String, Integer> contar(String texto) {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }

    /**
     * A palavra que mais aparece no texto, ou Optional.empty() se não houver palavras.
     * Em caso de empate, qualquer uma das empatadas serve.
     * Dica: reaproveite o método contar.
     */
    public static Optional<String> maisFrequente(String texto) {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }
}
