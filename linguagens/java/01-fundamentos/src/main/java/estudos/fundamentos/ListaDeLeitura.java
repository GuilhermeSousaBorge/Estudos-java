package estudos.fundamentos;

import java.util.List;
import java.util.Optional;

/**
 * EXERCÍCIO 4: Classe com estado, records, enums e streams.
 *
 * Uma lista pessoal de conteúdos para estudar (o embrião da "biblioteca de conteúdos").
 * Conceitos: seções 6 a 11 do CONCEITOS.md.
 * Rode só estes testes com: mvn test -Dtest=ListaDeLeituraTest
 *
 * Você decide como guardar os conteúdos (que coleção? que atributo?).
 */
public class ListaDeLeitura {

    /**
     * Adiciona um conteúdo. Se já existir um com o mesmo título
     * (ignorando maiúsculas/minúsculas), lança IllegalArgumentException.
     */
    public void adicionar(Conteudo conteudo) {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }

    /** Quantidade de conteúdos na lista. */
    public int tamanho() {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }

    /** Títulos dos conteúdos de um tipo, na ordem em que foram adicionados. */
    public List<String> titulosPorTipo(Tipo tipo) {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }

    /** Soma dos minutos de todos os conteúdos. Lista vazia dá 0. */
    public int tempoTotalEmMinutos() {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }

    /** Busca pelo título, ignorando maiúsculas/minúsculas. */
    public Optional<Conteudo> buscarPorTitulo(String titulo) {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }
}
