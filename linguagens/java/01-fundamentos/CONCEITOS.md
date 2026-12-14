# Conceitos: fundamentos de Java

Resumo dos conceitos usados nos exercícios deste módulo. Como venho do frontend, cada tópico tem uma comparação com JavaScript/TypeScript quando ajuda.

> Dica de estudo: depois de ler cada seção, feche o arquivo e tente explicar o conceito com suas palavras em `notas/`. Se não conseguir, volte aqui.

---

## 1. Como um programa Java roda

- **JDK** (Java Development Kit): o kit para desenvolver. Traz o compilador `javac` e a JVM.
- **JVM** (Java Virtual Machine): executa o *bytecode* (arquivos `.class`).
- **Fluxo:** `Arquivo.java` → `javac` compila → `Arquivo.class` (bytecode) → `java` executa na JVM.

Em JS o código é interpretado/compilado em tempo de execução pelo motor (V8). Em Java existe uma etapa de compilação **antes** de rodar, e é nela que muitos erros aparecem (tipos errados, método inexistente). Isso é parecido com o `tsc` do TypeScript, só que obrigatório.

## 2. Tipagem estática

Toda variável tem um tipo conhecido em tempo de compilação.

```java
int idade = 30;
String nome = "Ana";
var cidade = "Recife"; // o compilador infere String; continua estático
```

- `var` **não** é o `var` do JS: o tipo é inferido uma vez e não muda.
- Não existe `any`. O mais próximo é `Object`, mas usar isso é quase sempre sinal de design ruim.

## 3. Tipos primitivos x tipos de referência

| Primitivos | Referência |
| --- | --- |
| `int`, `long`, `double`, `boolean`, `char`... | `String`, `Integer`, `List`, qualquer classe |
| Guardam o valor direto | Guardam uma referência para um objeto |
| Nunca são `null` | Podem ser `null` |
| Comparar com `==` | Comparar conteúdo com `.equals()` |

Cada primitivo tem uma classe "embrulho" (*wrapper*): `int` → `Integer`, `double` → `Double`. Coleções só aceitam objetos, por isso se escreve `List<Integer>` e não `List<int>`.

**Armadilha clássica:** `"abc" == outraString` compara referências, não o texto. Use `"abc".equals(outraString)`.

## 4. Strings

- São **imutáveis**: métodos como `toLowerCase()` ou `trim()` devolvem uma nova String.
- Métodos úteis: `length()`, `charAt(i)`, `substring(a, b)`, `split(regex)`, `isBlank()`, `strip()`, `toLowerCase()`, `contains()`, `replaceAll(regex, troca)`.
- Para montar texto em laço, use `StringBuilder` (evita criar várias Strings intermediárias).

## 5. Controle de fluxo

`if/else`, `for`, `while`, `do/while` e `switch` funcionam como em JS. Novidades úteis:

```java
for (String item : lista) { ... }           // for-each, parecido com for...of

String tipo = switch (codigo) {             // switch como expressão (Java 14+)
    case 1 -> "livro";
    case 2 -> "vídeo";
    default -> "outro";
};
```

## 6. Métodos e classes

Em Java todo código fica dentro de uma classe.

- `static`: o método pertence à classe, não a um objeto. Chamado como `Textos.ehPalindromo("arara")`.
- Sem `static`: precisa de um objeto criado com `new`.
- Modificadores de acesso: `public` (todos veem), `private` (só a própria classe), sem modificador (só o mesmo pacote).

## 7. Coleções

As três interfaces que mais uso:

| Interface | Implementação comum | Equivalente em JS | Quando usar |
| --- | --- | --- | --- |
| `List<T>` | `ArrayList` | `Array` | Ordem importa, aceita repetidos |
| `Set<T>` | `HashSet` | `Set` | Sem repetidos |
| `Map<K, V>` | `HashMap` | `Map` / objeto literal | Chave → valor |

```java
List<String> nomes = new ArrayList<>();
nomes.add("Ana");

Map<String, Integer> contagem = new HashMap<>();
contagem.merge("java", 1, Integer::sum); // soma 1 ou cria com 1

List<String> fixa = List.of("a", "b");  // imutável: add() lança exceção
```

Boa prática: declarar pelo tipo da interface (`List<String> x = new ArrayList<>()`). Assim dá para trocar a implementação sem mudar o resto do código.

## 8. Streams (o "map/filter/reduce" do Java)

```java
List<String> livros = conteudos.stream()
    .filter(c -> c.tipo() == Tipo.LIVRO)
    .map(Conteudo::titulo)
    .toList();
```

Parecido com `array.filter(...).map(...)`. A diferença é que o stream é preguiçoso: nada roda até uma operação final (`toList()`, `count()`, `sum()`...).

Não é obrigatório usar streams. Um `for` claro é melhor que um stream confuso.

## 9. Records

Forma curta de criar uma classe que só carrega dados, imutável. Parecido com um `type` do TypeScript que já vem com construtor, getters, `equals`, `hashCode` e `toString`.

```java
public record Conteudo(String titulo, Tipo tipo, int minutos) {}

var c = new Conteudo("Clean Code", Tipo.LIVRO, 600);
c.titulo(); // "Clean Code"
```

## 10. Enums

Um conjunto fechado de valores. Mais forte que uma união de strings do TS, porque o compilador impede valores inválidos.

```java
public enum Tipo { LIVRO, VIDEO, ARTIGO }
```

## 11. `null` e `Optional`

- Qualquer referência pode ser `null`, e chamar método nela gera `NullPointerException`.
- `Optional<T>` deixa explícito que um resultado pode não existir (parecido com `T | undefined`).

```java
Optional<Conteudo> achado = buscarPorTitulo("x");
achado.ifPresent(c -> System.out.println(c.titulo()));
String titulo = achado.map(Conteudo::titulo).orElse("não encontrado");
```

Use `Optional` como **retorno** de métodos; evite usá-lo em atributos e parâmetros.

## 12. Exceções

- Lançar: `throw new IllegalArgumentException("lista vazia");`
- Tratar: `try { ... } catch (TipoDaExcecao e) { ... }`.
- **Checked** (ex.: `IOException`): o compilador obriga a tratar ou declarar com `throws`.
- **Unchecked** (herdam de `RuntimeException`, ex.: `IllegalArgumentException`): não obrigam.

Regra prática: lance `IllegalArgumentException` quando quem chamou passou um argumento inválido. Falhar cedo com uma mensagem clara é melhor que devolver um valor sem sentido.

## 13. Maven (o "npm" do Java)

| Maven | npm |
| --- | --- |
| `pom.xml` | `package.json` |
| `~/.m2/repository` | `node_modules` (global) |
| `mvn test` | `npm test` |
| `mvn compile` | `npm run build` |

Estrutura padrão de pastas (o Maven espera exatamente assim):

```
src/main/java   → código da aplicação
src/test/java   → testes
target/         → saída da compilação (ignorado no Git)
```

## 14. Testes com JUnit

```java
@Test
void calculaMediaDeTresNumeros() {
    assertEquals(2.0, Estatisticas.media(List.of(1, 2, 3)));
}

@Test
void listaVaziaLancaExcecao() {
    assertThrows(IllegalArgumentException.class, () -> Estatisticas.media(List.of()));
}
```

- Cada método com `@Test` é um caso de teste.
- O nome do método descreve o comportamento esperado.
- Para rodar um só: `mvn test -Dtest=EstatisticasTest`.

---

## Para conferir se aprendi

Consigo responder, sem consultar:

- [ ] Qual a diferença entre JDK e JVM?
- [ ] Por que `==` entre duas Strings pode dar `false` mesmo com o mesmo texto?
- [ ] Quando usar `List`, `Set` ou `Map`?
- [ ] O que um `record` gera automaticamente?
- [ ] Quando lançar uma exceção em vez de devolver `null`?
- [ ] Qual a diferença entre exceção checked e unchecked?

## Referências oficiais

- [Dev.java – Learn](https://dev.java/learn/) (tutorial oficial da Oracle)
- [Documentação da API Java 21](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Guia do usuário JUnit](https://docs.junit.org/)
- [Maven in 5 Minutes](https://maven.apache.org/guides/getting-started/maven-in-five-minutes.html)
