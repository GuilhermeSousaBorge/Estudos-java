package estudos.poo;

import java.util.ArrayList;
import java.util.List;

/**
 * EXERCÍCIO 3 (parte 4): usa qualquer Filtro sem saber qual é (polimorfismo).
 *
 * Repare: Catalogo TEM uma lista (composição). Ele não É uma lista (herança).
 */
public class Catalogo {

    private final List<Conteudo> conteudos = new ArrayList<>();

    public void adicionar(Conteudo conteudo) {
        conteudos.add(conteudo);
    }

    /** Conteúdos aceitos pelo filtro, na ordem em que foram adicionados. */
    public List<Conteudo> filtrar(Filtro filtro) {
        throw new UnsupportedOperationException("Exercício: implemente este método");
    }
}
