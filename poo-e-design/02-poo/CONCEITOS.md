# Conceitos: programação orientada a objetos em Java

Resumo dos conceitos usados nos exercícios deste módulo, com comparações com JavaScript/TypeScript quando ajuda. O módulo 01 já mostrou classes com métodos `static`. Aqui o foco é em **objetos**: dados + comportamento juntos, protegidos por regras.

> Dica de estudo: depois de ler cada seção, feche o arquivo e tente explicar o conceito com suas palavras em `notas/`. Se não conseguir, volte aqui.

---

## 1. Classe e objeto

- **Classe** é o molde. **Objeto** (ou instância) é cada coisa criada a partir dele com `new`.
- Cada objeto tem o **seu próprio estado** (os valores dos atributos) e compartilha o **comportamento** (os métodos) da classe.

```java
Progresso clean = new Progresso(464);
Progresso effective = new Progresso(412);
clean.avancar(10);   // só o "clean" muda
```

Em JS/TS a sintaxe de `class` é quase igual. A diferença grande é que em Java os atributos precisam ser declarados com tipo, e não dá para adicionar um atributo novo num objeto depois de criado (`obj.qualquerCoisa = 1` não compila).

## 2. Encapsulamento

Encapsular é **esconder o estado** e só permitir mudanças por métodos que garantem as regras (as *invariantes*) do objeto.

```java
public class Progresso {
    private int paginaAtual;        // ninguém de fora altera direto

    public void avancar(int paginas) {
        // aqui você valida antes de mudar
    }

    public int paginaAtual() {       // leitura liberada
        return paginaAtual;
    }
}
```

- Atributos quase sempre `private`.
- **Evite setters automáticos** (`setPaginaAtual(int)`): eles deixam qualquer um colocar o objeto num estado inválido. Prefira métodos com nome de ação (`avancar`, `concluir`).
- Getters em Java moderno podem ter o nome do próprio atributo (`paginaAtual()`), como nos records. O estilo `getPaginaAtual()` também é comum, principalmente em frameworks como Spring.

JS tem campos privados com `#` (`#paginaAtual`), e TS tem `private`. No TS, `private` some depois de compilar. Em Java, `private` vale de verdade em tempo de execução.

## 3. Construtores e factory methods

- O **construtor** roda no `new` e é o lugar de validar os argumentos. Se a validação falhar, lance exceção: assim **nunca existe** um objeto inválido.
- `this.total = total;` diferencia o atributo (`this.total`) do parâmetro (`total`).
- **Factory method** é um método `static` que cria o objeto. Vantagens: tem nome (`Duracao.deHoras(2)` é mais claro que `new Duracao(120)`) e pode limpar a entrada antes de criar. Para obrigar o uso dele, deixe o construtor `private`.

Você já usou vários: `List.of(...)`, `Optional.of(...)`, `Map.of(...)`.

## 4. Imutabilidade

Um objeto **imutável** não muda depois de criado. Para "mudar", você cria outro.

```java
Duracao trinta = Duracao.deMinutos(30);
Duracao noventa = trinta.somar(Duracao.deHoras(1));  // trinta continua 30
```

Como fazer: atributos `private final`, sem métodos que alterem estado, e métodos que devolvem novos objetos.

Isso é a mesma ideia do estado no React: você não faz `state.lista.push(x)`, você cria uma lista nova com spread. Objetos imutáveis podem ser compartilhados sem medo, porque ninguém consegue alterar "por baixo".

Records (módulo 01) já são imutáveis. Classes, você precisa fazer na mão.

## 5. `equals`, `hashCode` e `toString`

Toda classe herda esses três métodos de `Object`. O padrão nem sempre serve:

| Método | Padrão de `Object` | Quando sobrescrever |
| --- | --- | --- |
| `equals` | igual só se for **o mesmo objeto** na memória (como `===` no JS) | quando dois objetos com os mesmos dados devem ser considerados iguais |
| `hashCode` | um número ligado ao objeto na memória | **sempre** que sobrescrever `equals` |
| `toString` | algo como `Isbn@1b6d3586` | quando quiser um texto legível em logs e mensagens de erro |

**O contrato:** se `a.equals(b)` é `true`, então `a.hashCode() == b.hashCode()` **obrigatoriamente**. `HashSet` e `HashMap` usam o `hashCode` para achar o "balde" e depois o `equals` para comparar. Se você esquecer o `hashCode`, um `HashSet` aceita duplicados e o `HashMap.get` não acha a chave.

Um `equals` bem escrito:

```java
@Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Duracao outra)) return false;   // também trata o null
    return minutos == outra.minutos;
}

@Override
public int hashCode() {
    return Integer.hashCode(minutos);   // com vários campos: Objects.hash(a, b, c)
}
```

`@Override` pede para o compilador conferir que você está mesmo sobrescrevendo um método. Se errar o nome ou o tipo do parâmetro (ex.: `equals(Duracao o)`), ele avisa.

Records geram `equals`, `hashCode` e `toString` sozinhos. Use classe quando precisar controlar a criação (como limpar os hífens do ISBN antes de guardar).

## 6. Interfaces

Uma interface é um **contrato**: diz quais métodos existem, sem dizer como funcionam.

```java
public interface Filtro {
    boolean aceita(Conteudo conteudo);
}

public class PorTipo implements Filtro {
    @Override
    public boolean aceita(Conteudo conteudo) { ... }
}
```

- Uma classe pode implementar **várias** interfaces.
- `default` permite colocar um método com implementação dentro da interface. Todas as classes que implementam ganham esse método de graça.

Diferença importante para o TS: a interface do TS é **estrutural** (se tem o formato certo, serve) e some depois de compilar. A de Java é **nominal**: a classe precisa declarar `implements Filtro`, e a interface existe em tempo de execução (dá para testar com `instanceof`).

## 7. Polimorfismo

Polimorfismo é poder usar objetos diferentes **pelo mesmo contrato**, sem saber qual é a classe concreta.

```java
public List<Conteudo> filtrar(Filtro filtro) {
    // não importa se é PorTipo, DuracaoMaxima ou uma lambda: só chamo aceita()
}
```

O `Catalogo` não precisa mudar quando surge um filtro novo. Esse é o ganho: **código aberto para extensão e fechado para modificação** (o "O" do SOLID, que você verá mais à frente).

## 8. Interfaces funcionais e lambdas

Uma interface com **um único método abstrato** é uma *interface funcional*. Qualquer lambda com a mesma "forma" vira uma instância dela:

```java
Filtro curtos = c -> c.minutos() <= 15;
catalogo.filtrar(c -> c.titulo().contains("Spring"));
```

É o equivalente aos callbacks do JS (`array.filter(c => c.minutos <= 15)`), só que com tipo. A anotação `@FunctionalInterface` é opcional, mas faz o compilador garantir que só existe um método abstrato.

Métodos `default` que **devolvem outra lambda** permitem combinar comportamentos, como funções de ordem superior no JS:

```java
default Filtro negar() {
    return c -> !this.aceita(c);
}
```

O Java já tem interfaces funcionais prontas em `java.util.function`: `Predicate<T>` (é o nosso `Filtro` genérico), `Function<T, R>`, `Supplier<T>`, `Consumer<T>`.

## 9. Herança e classes abstratas

```java
public abstract class Midia {
    private final String titulo;

    protected Midia(String titulo) { this.titulo = titulo; }

    public String titulo() { return titulo; }

    public abstract int minutos();          // cada filha implementa
}

public class Video extends Midia {
    private final int minutos;

    public Video(String titulo, int minutos) {
        super(titulo);                      // chama o construtor da mãe
        this.minutos = minutos;
    }

    @Override
    public int minutos() { return minutos; }
}
```

- `extends`: herda atributos e métodos. Java só permite **uma** classe mãe.
- `abstract`: a classe não pode ser instanciada e pode ter métodos sem corpo.
- `protected`: visível para as filhas (e para o mesmo pacote).
- `super(...)`: chama o construtor da mãe.

**Cuidado com herança.** A filha fica acoplada aos detalhes da mãe: uma mudança na mãe pode quebrar as filhas sem você perceber. O exemplo clássico é estender `ArrayList` para criar uma "lista que conta inserções": `addAll` chama `add` por dentro, e a contagem sai dobrada. Use herança só quando a relação for realmente "é um" **e** você controlar as duas classes.

## 10. Composição em vez de herança

Composição é **ter** um objeto em vez de **ser** um.

```java
public class Catalogo {                                  // Catalogo TEM uma lista
    private final List<Conteudo> conteudos = new ArrayList<>();
}
// em vez de: public class Catalogo extends ArrayList<Conteudo>
```

Vantagens: você expõe só os métodos que fazem sentido (ninguém consegue chamar `catalogo.clear()` sem querer), e pode trocar a implementação interna sem afetar quem usa.

Combinar filtros com `e(...)` e `negar()` também é composição: um filtro novo é montado a partir de outros, sem criar uma hierarquia de classes.

Regra prática: **comece com composição + interfaces**. Recorra à herança quando ela claramente simplificar.

## 11. `sealed`, records e `switch` com padrões

Às vezes você quer o contrário de uma interface aberta: um conjunto **fechado** de variações conhecidas.

```java
public sealed interface Item permits Livro, Video, Podcast {
    String titulo();
}

public record Livro(String titulo, int paginas) implements Item { }
public record Video(String titulo, int minutos) implements Item { }
```

Com isso, o `switch` sabe todos os casos possíveis e dispensa o `default`:

```java
int minutos = switch (item) {
    case Livro livro -> livro.paginas() * 2;
    case Video video -> video.minutos();
    case Podcast podcast -> ...;
};
```

Se amanhã você criar um `Curso implements Item` e esquecer de tratar no `switch`, **o código não compila**. Esse é o ganho.

Para quem vem do TS, isso é a mesma ideia das *discriminated unions*:

```ts
type Item = { tipo: "livro"; paginas: number } | { tipo: "video"; minutos: number };
switch (item.tipo) { case "livro": ...; case "video": ... }
```

**Construtor compacto** em records serve para validar:

```java
public record Livro(String titulo, int paginas) implements Item {
    public Livro {                                // sem parênteses: os campos já existem
        if (paginas <= 0) throw new IllegalArgumentException("...");
    }
}
```

**Quando usar o quê:** interface aberta + polimorfismo (seção 7) quando **novos tipos** vão surgir com frequência e cada um sabe o que fazer. `sealed` + `switch` quando os tipos são poucos e fixos, e o que muda com frequência são as **operações** sobre eles.

---

## Para conferir se aprendi

Consigo responder, sem consultar:

- [ ] Por que setters para todos os atributos quebram o encapsulamento?
- [ ] Qual a vantagem de um factory method sobre um construtor público?
- [ ] O que acontece com um `HashSet` se eu sobrescrever `equals` e esquecer o `hashCode`?
- [ ] Qual a diferença entre interface em Java e em TypeScript?
- [ ] O que é uma interface funcional e por que uma lambda "vira" uma?
- [ ] Dê um exemplo em que herança cria problema e como composição resolveria.
- [ ] Quando eu escolheria `sealed` + `switch` em vez de polimorfismo com interface aberta?

## Referências oficiais

- [Dev.java: Classes and Objects](https://dev.java/learn/classes-objects/)
- [Dev.java: Interfaces](https://dev.java/learn/interfaces/)
- [Dev.java: Inheritance](https://dev.java/learn/inheritance/)
- [Dev.java: Lambda Expressions](https://dev.java/learn/lambdas/)
- [Dev.java: Pattern Matching](https://dev.java/learn/pattern-matching/)
- [JEP 409: Sealed Classes](https://openjdk.org/jeps/409)
- [Javadoc de `Object.equals` e `hashCode`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html)
