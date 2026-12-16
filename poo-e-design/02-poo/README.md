# Módulo 02: Programação orientada a objetos em Java

Segundo módulo de Java. Objetivo: modelar o domínio com objetos que **se protegem sozinhos** (encapsulamento), trocar comportamentos sem mexer em quem usa (interfaces e polimorfismo) e saber escolher entre herança, composição e tipos selados. Os exercícios usam o mesmo domínio da biblioteca de conteúdos, que vai virar o MVP.

**Áreas do mapa:** 6 (POO e design), 2 (linguagens).
**Pré-requisito:** [módulo 01](../../linguagens/java/01-fundamentos/) concluído.
**Tempo estimado:** 2 a 3 semanas, a 2h por dia.

## Como este módulo está organizado

```
02-poo/
├── CONCEITOS.md   ← teoria resumida, leia primeiro
├── README.md      ← este arquivo: roteiro, exercícios e dicas
├── pom.xml        ← Maven (Java 21 + JUnit), igual ao módulo 01
└── src/
    ├── main/java/estudos/poo/   ← código (exemplo + exercícios)
    └── test/java/estudos/poo/   ← testes que definem o comportamento esperado
```

## Como rodar

```bash
cd poo-e-design/02-poo
mvn test                          # roda todos os testes
mvn test -Dtest=ProgressoTest     # roda os testes de um exercício
```

Como no módulo 01, **os testes dos exercícios começam falhando**. Só o exemplo resolvido (`Duracao`) já passa.

## Roteiro

1. Leia o [CONCEITOS.md](CONCEITOS.md), seções 1 a 5.
2. Estude o exemplo resolvido: [`Duracao.java`](src/main/java/estudos/poo/Duracao.java) e [`DuracaoTest.java`](src/test/java/estudos/poo/DuracaoTest.java). Repare no construtor privado, nos factory methods, no `somar` que devolve um objeto novo e no trio `equals`/`hashCode`/`toString`.
3. Faça os exercícios 1 e 2.
4. Leia as seções 6 a 8 e faça o exercício 3.
5. Leia as seções 9 a 11 e faça o exercício 4.
6. Para cada exercício, como antes: leia o comentário e o teste, rode, **leia a mensagem de erro**, implemente, e releia a solução.
7. No fim, responda o checklist do CONCEITOS.md e escreva um resumo em `notas/`.

Regra: não apague nem altere os testes para fazê-los passar.

Novidade deste módulo: em alguns exercícios **você decide os atributos**. Os arquivos só têm os métodos públicos. Pensar em "o que esse objeto precisa guardar?" e "o que pode ser `final`?" faz parte do exercício.

## Exercícios

| # | Arquivo | Conceitos | Status |
| --- | --- | --- | :---: |
| 1 | [`Progresso`](src/main/java/estudos/poo/Progresso.java) | encapsulamento, estado, invariantes | ⬜ |
| 2 | [`Isbn`](src/main/java/estudos/poo/Isbn.java) | objeto de valor, factory method, `equals`/`hashCode` | ⬜ |
| 3 | [`Filtro`](src/main/java/estudos/poo/Filtro.java), [`PorTipo`](src/main/java/estudos/poo/PorTipo.java), [`DuracaoMaxima`](src/main/java/estudos/poo/DuracaoMaxima.java), [`Catalogo`](src/main/java/estudos/poo/Catalogo.java) | interfaces, polimorfismo, lambdas, composição | ⬜ |
| 4 | [`Item`](src/main/java/estudos/poo/Item.java), [`Livro`](src/main/java/estudos/poo/Livro.java), [`Video`](src/main/java/estudos/poo/Video.java), [`Podcast`](src/main/java/estudos/poo/Podcast.java), [`TempoDeConsumo`](src/main/java/estudos/poo/TempoDeConsumo.java) | `sealed`, construtor compacto, `switch` com padrões | ⬜ |

Testes de cada um: `ProgressoTest`, `IsbnTest`, `FiltroTest` e `TempoDeConsumoTest`.

Troque ⬜ por 🟩 quando todos os testes do exercício passarem.

## Dicas progressivas

Só abra uma dica depois de tentar por pelo menos 15 minutos. Abra uma de cada vez.

### Exercício 1: Progresso

<details><summary>Dica 1</summary>

Você precisa de dois atributos: o total e a página atual. Um deles nunca muda depois do construtor, então pode ser `final`. O outro não.
</details>

<details><summary>Dica 2</summary>

Em `avancar`, valide **antes** de alterar qualquer coisa. Se lançar a exceção no meio, o objeto pode ficar num estado pela metade. `Math.min` ajuda a não passar do total.
</details>

<details><summary>Dica 3</summary>

Percentual: cuidado com a ordem das contas com `int`. `atual / total * 100` dá 0 quase sempre (por quê?). Multiplique antes de dividir.
</details>

### Exercício 2: Isbn

<details><summary>Dica 1</summary>

Siga o `Duracao`: atributo `private final`, construtor `private` que recebe o valor já limpo, e o factory method `de` fazendo a limpeza e a validação antes de chamar `new Isbn(...)`.
</details>

<details><summary>Dica 2</summary>

Para limpar, `replace` resolve (lembra da diferença entre `replace` e `replaceAll` do módulo 01). Para validar "exatamente 13 dígitos", `matches` com a regex `\\d{13}` funciona.
</details>

<details><summary>Dica 3</summary>

`equals` e `hashCode` podem delegar para os da `String` que você guardou. Não esqueça o `@Override` e de tratar o caso em que o outro objeto não é um `Isbn`.
</details>

### Exercício 3: Filtros

<details><summary>Dica 1</summary>

Comece por `PorTipo` e `DuracaoMaxima`: são classes com um atributo e um `aceita` de uma linha. Depois `Catalogo.filtrar`, e por último os métodos `default` da interface.
</details>

<details><summary>Dica 2</summary>

`Catalogo.filtrar` com streams: `filter` recebe um `Predicate`. Você pode passar `filtro::aceita` (method reference), que é o mesmo que `c -> filtro.aceita(c)`.
</details>

<details><summary>Dica 3</summary>

Os métodos `default` devolvem uma **lambda nova** que chama o `aceita` deste filtro (`this`) e, no caso do `e`, o do outro também. Algo como `return c -> ... && ...;`.
</details>

### Exercício 4: Itens

<details><summary>Dica 1</summary>

Comece pelas validações nos construtores compactos dos três records. `isBlank()` cobre texto vazio e só com espaços, mas cuidado: chamar em `null` lança `NullPointerException`. Teste o `null` primeiro.
</details>

<details><summary>Dica 2</summary>

`emMinutos` é um `switch (item)` com um `case` por tipo, cada um já com a variável do tipo certo (`case Livro livro -> ...`). Repare que não precisa de `default`. Tente apagar um `case` e veja o erro do compilador.
</details>

<details><summary>Dica 3</summary>

Podcast: `minutos / velocidade` já dá `double` porque `velocidade` é `double`. `Math.ceil` arredonda para cima, mas devolve `double`: precisa de um cast para `int`. O `total` é igual ao `tempoTotalEmMinutos` do módulo 01.
</details>

## Desafios extras (opcionais)

- `Isbn`: valide também o **dígito verificador** do ISBN-13 (pesquise a regra: pesos 1 e 3 alternados). Escreva os testes antes.
- Adicione um `Filtro ou(Filtro outro)` em `Filtro`, com testes.
- Refatoração com rede de segurança: volte no `ListaDeLeitura` do módulo 01 e troque o `titulosPorTipo` por um método que recebe um filtro. Rode os testes antigos para garantir que nada quebrou.
- Crie um `Curso` no `Item` e veja o que o compilador diz sobre o `switch` do `TempoDeConsumo`.

## Próximo módulo

Depois deste, o caminho segue para o primeiro projeto em `projetos/`: a API da biblioteca de conteúdos com Spring Boot. As classes que você criou aqui (`Isbn`, `Progresso`, filtros) são um bom ponto de partida para o domínio dela.
