package estudos.poo;

/**
 * EXERCÍCIO 1: Encapsulamento e estado.
 *
 * Guarda o progresso de leitura de um conteúdo com N páginas.
 * O objetivo é que seja IMPOSSÍVEL deixar o objeto num estado inválido
 * (página negativa, página maior que o total...), não importa quem o use.
 *
 * Conceitos: seções 1 a 3 do CONCEITOS.md.
 * Rode só estes testes com: mvn test -Dtest=ProgressoTest
 */
public class Progresso {

    // Declare aqui os atributos de que você precisa. Pense: quais devem ser final?

    /**
     * Começa na página 0. Total menor ou igual a 0 deve lançar IllegalArgumentException.
     */
    public Progresso(int totalDePaginas) {
        throw new UnsupportedOperationException("Exercício: implemente este construtor");
    }

    /**
     * Avança a quantidade de páginas lidas. Quantidade menor ou igual a 0 lança
     * IllegalArgumentException. Se passar do total, para no total (não lança).
     */
    public void avancar(int paginas) {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }

    public int paginaAtual() {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }

    public int totalDePaginas() {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }

    /**
     * Percentual lido, de 0 a 100, arredondado para baixo. Ex.: 1 de 3 páginas dá 33.
     */
    public int percentual() {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }

    public boolean concluido() {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }
}
