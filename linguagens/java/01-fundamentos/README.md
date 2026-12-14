# Módulo 01: Fundamentos de Java

Primeiro módulo de Java. Objetivo: escrever programas simples em Java, entender os tipos e as coleções principais e já começar com testes automatizados.

**Áreas do mapa:** 1 (lógica), 2 (linguagens), 11 (testes, primeiro contato).
**Tempo estimado:** 2 a 3 semanas, a 2h por dia.

## Como este módulo está organizado

```
01-fundamentos/
├── CONCEITOS.md   ← teoria resumida, leia primeiro
├── README.md      ← este arquivo: roteiro, exercícios e dicas
├── pom.xml        ← configuração do Maven (Java 21 + JUnit)
└── src/
    ├── main/java/estudos/fundamentos/   ← código (exemplo + exercícios)
    └── test/java/estudos/fundamentos/   ← testes que definem o comportamento esperado
```

## Como rodar

Pré-requisitos: JDK 21 (ou mais novo) e Maven instalados. Confira com `java -version` e `mvn -v`.

```bash
cd linguagens/java/01-fundamentos
mvn test                          # roda todos os testes
mvn test -Dtest=TextosTest        # roda os testes de um exercício
```

No começo **os testes dos exercícios vão falhar**. Isso é esperado: os métodos ainda lançam `UnsupportedOperationException`. Seu trabalho é fazer cada teste passar. Só o exemplo resolvido (`Temperatura`) já passa.

## Roteiro

1. Leia o [CONCEITOS.md](CONCEITOS.md), seções 1 a 6.
2. Estude o exemplo resolvido: [`Temperatura.java`](src/main/java/estudos/fundamentos/Temperatura.java) e o teste [`TemperaturaTest.java`](src/test/java/estudos/fundamentos/TemperaturaTest.java). Rode `mvn test -Dtest=TemperaturaTest` e veja passar.
3. Faça os exercícios na ordem abaixo. Para cada um:
   - leia o comentário do método e o teste correspondente;
   - rode o teste e **leia a mensagem de erro** antes de escrever código;
   - implemente até passar;
   - releia sua solução: dá para deixar mais clara?
4. Quando todos passarem, responda o checklist do fim do CONCEITOS.md e escreva um resumo em `notas/`.

Regra: não apague nem altere os testes para fazê-los passar. Se achar que um teste está errado, anote o porquê e discuta.

## Exercícios

| # | Arquivo | Conceitos | Status |
| --- | --- | --- | :---: |
| 1 | [`Textos`](src/main/java/estudos/fundamentos/Textos.java) | Strings, laços, `StringBuilder` | ⬜ |
| 2 | [`Estatisticas`](src/main/java/estudos/fundamentos/Estatisticas.java) | `List`, primitivos x wrappers, exceções | ⬜ |
| 3 | [`ContadorDePalavras`](src/main/java/estudos/fundamentos/ContadorDePalavras.java) | `Map`, regex simples, `Optional` | ⬜ |
| 4 | [`ListaDeLeitura`](src/main/java/estudos/fundamentos/ListaDeLeitura.java) | classe com estado, `record`, `enum`, streams | ⬜ |

Troque ⬜ por 🟩 quando todos os testes do exercício passarem.

## Dicas progressivas

Só abra uma dica depois de tentar por pelo menos 15 minutos. Abra uma de cada vez.

### Exercício 1: Textos

<details><summary>Dica 1</summary>

Para inverter, percorra a String do último índice (`length() - 1`) até o 0 usando `charAt(i)`.
</details>

<details><summary>Dica 2</summary>

`StringBuilder` tem um método que inverte o conteúdo. Procure na documentação. Vale fazer das duas formas e comparar.
</details>

<details><summary>Dica 3</summary>

Para o palíndromo: primeiro "limpe" o texto (minúsculas, só letras e dígitos), depois compare com a versão invertida. `replaceAll` com uma expressão regular de "tudo que não é a-z ou 0-9" ajuda.
</details>

### Exercício 2: Estatisticas

<details><summary>Dica 1</summary>

Valide a entrada no começo do método. Como as duas funções validam igual, um método `private static` evita repetição.
</details>

<details><summary>Dica 2</summary>

Cuidado com divisão inteira: `10 / 4` dá `2` em Java. Pelo menos um dos lados precisa ser `double`.
</details>

<details><summary>Dica 3</summary>

Para o maior, comece com o primeiro elemento da lista, não com `0`. Por quê? Olhe o teste com números negativos.
</details>

### Exercício 3: ContadorDePalavras

<details><summary>Dica 1</summary>

`split` com uma regex que represente "um ou mais caracteres que não são letra nem dígito" separa as palavras. Em Java, `\p{L}` representa qualquer letra, inclusive acentuadas.
</details>

<details><summary>Dica 2</summary>

`split` pode gerar uma String vazia no início. Ignore palavras vazias.
</details>

<details><summary>Dica 3</summary>

`Map.merge(chave, 1, Integer::sum)` soma 1 se a chave existir e cria com 1 se não existir. Para a mais frequente, procure o maior valor entre as entradas (`entrySet()`) do mapa.
</details>

### Exercício 4: ListaDeLeitura

<details><summary>Dica 1</summary>

A classe precisa de um atributo `private final` para guardar os conteúdos. A ordem importa nos testes: qual coleção mantém a ordem de inserção?
</details>

<details><summary>Dica 2</summary>

Implemente `buscarPorTitulo` antes de `adicionar`: ele ajuda a checar duplicados. `equalsIgnoreCase` compara Strings ignorando maiúsculas.
</details>

<details><summary>Dica 3</summary>

Com streams: `filter` + `map` + `toList()` para os títulos, `mapToInt(...).sum()` para o total, `filter(...).findFirst()` para a busca.
</details>

## Desafios extras (opcionais)

- Em `Conteudo`, adicione um construtor compacto que rejeite título em branco e minutos negativos. Escreva os testes antes.
- Faça o palíndromo funcionar com acentos ("Socorram-me, subi no ônibus em Marrocos"). Pesquise `java.text.Normalizer`.
- Crie um `main` que lê conteúdos digitados no terminal e mostra o tempo total.

## Próximo módulo

`02-poo` em `poo-e-design/`: interfaces, composição x herança e um pouco de refatoração usando os testes deste módulo como rede de segurança. Depois disso, o primeiro projeto em `projetos/`: a API da biblioteca de conteúdos com Spring Boot.
