# Estudos Full Stack

Repositório de estudos para me tornar capaz de levar uma ideia até um produto publicado: planejar, desenvolver, testar, publicar, manter e evoluir aplicações completas.

- **Ponto de partida:** desenvolvedor frontend júnior, estudando backend.
- **Ritmo:** 2 horas por dia.
- **Princípio:** construir cedo. Cada área é estudada até o ponto em que dá para usá-la num projeto, e aprofundada quando o projeto exigir.

> O nome do repositório ainda é `Estudos-java`, mas o conteúdo cobre full stack em geral. O nome vai mudar.

## Como ler este mapa

Cada área tem um **nível** e um **status**.

| Nível | Significado |
| --- | --- |
| **F** · Fundamental | Necessário para construir qualquer aplicação completa. Vem primeiro. |
| **I** · Intermediário | Necessário para trabalhar com autonomia: publicar, testar e manter. |
| **A** · Avançado | Necessário para sistemas maiores: escala, arquitetura, operação. |

| Status | Quando usar |
| --- | --- |
| ⬜ Não iniciado | Ainda não comecei a estudar. |
| 🟨 Estudando | Estou aprendendo os conceitos, mas ainda não usei num projeto próprio. |
| 🟩 Praticado | Usei num projeto sem seguir tutorial passo a passo e consigo explicar o que fiz. |

Para mudar um status, basta editar a tabela abaixo e trocar o ícone.

## Status por área

| # | Área | Nível | Status | Pré-requisitos |
| --- | --- | :---: | :---: | --- |
| 1 | Lógica de programação e algoritmos | F | ⬜ Não iniciado | — |
| 2 | Linguagens de programação e paradigmas | F | ⬜ Não iniciado | 1 |
| 3 | Git e controle de versão | F | ⬜ Não iniciado | — |
| 4 | Sistemas operacionais e redes (terminal, HTTP, DNS) | F | ⬜ Não iniciado | — |
| 5 | Estruturas de dados e complexidade | F | ⬜ Não iniciado | 1, 2 |
| 6 | Programação orientada a objetos e princípios de design | F | ⬜ Não iniciado | 2 |
| 7 | Desenvolvimento frontend e interfaces | F | ⬜ Não iniciado | 2, 4 |
| 8 | Bancos de dados relacionais (SQL) | F | ⬜ Não iniciado | 1 |
| 9 | Desenvolvimento backend e APIs | F | ⬜ Não iniciado | 2, 4, 6 |
| 10 | Modelagem de dados e persistência | I | ⬜ Não iniciado | 8, 9 |
| 11 | Testes automatizados e qualidade de código | I | ⬜ Não iniciado | 6, 9 |
| 12 | Segurança de aplicações (autenticação, autorização, validação) | I | ⬜ Não iniciado | 4, 9 |
| 13 | Infraestrutura, servidores e hospedagem | I | ⬜ Não iniciado | 4, 9 |
| 14 | Docker e containerização | I | ⬜ Não iniciado | 4, 13 |
| 15 | CI/CD e automação | I | ⬜ Não iniciado | 3, 11, 14 |
| 16 | Bancos não relacionais (NoSQL) | I | ⬜ Não iniciado | 8, 10 |
| 17 | Arquitetura de software e padrões de projeto | A | ⬜ Não iniciado | 6, 9, 11 |
| 18 | Cloud computing | A | ⬜ Não iniciado | 13, 14 |
| 19 | Observabilidade, logs e monitoramento | A | ⬜ Não iniciado | 13 |
| 20 | Manutenção, escalabilidade e evolução de sistemas | A | ⬜ Não iniciado | 10, 17, 19 |

## Árvore de pré-requisitos

Uma seta `A --> B` significa "A ajuda a entender B". Não é preciso dominar A por completo antes de começar B: basta o suficiente para usar.

```mermaid
flowchart TD
    subgraph F[Fundamental]
        LOG[1. Lógica e algoritmos]
        LING[2. Linguagens e paradigmas]
        GIT[3. Git]
        SO[4. SO e redes]
        ED[5. Estruturas de dados]
        POO[6. POO e design]
        FRONT[7. Frontend]
        SQL[8. Banco relacional]
        BACK[9. Backend e APIs]
    end

    subgraph I[Intermediário]
        MOD[10. Modelagem de dados]
        TEST[11. Testes e qualidade]
        SEG[12. Segurança]
        INFRA[13. Infra e hospedagem]
        DOCKER[14. Docker]
        CICD[15. CI/CD]
        NOSQL[16. NoSQL]
    end

    subgraph A[Avançado]
        ARQ[17. Arquitetura e padrões]
        CLOUD[18. Cloud]
        OBS[19. Observabilidade]
        EVO[20. Manutenção e escala]
    end

    LOG --> LING
    LOG --> ED
    LING --> ED
    LING --> POO
    LING --> FRONT
    SO --> FRONT
    LOG --> SQL
    LING --> BACK
    SO --> BACK
    POO --> BACK

    SQL --> MOD
    BACK --> MOD
    POO --> TEST
    BACK --> TEST
    SO --> SEG
    BACK --> SEG
    SO --> INFRA
    BACK --> INFRA
    INFRA --> DOCKER
    GIT --> CICD
    TEST --> CICD
    DOCKER --> CICD
    MOD --> NOSQL

    POO --> ARQ
    BACK --> ARQ
    TEST --> ARQ
    INFRA --> CLOUD
    DOCKER --> CLOUD
    INFRA --> OBS
    MOD --> EVO
    ARQ --> EVO
    OBS --> EVO
```

## Hierarquia de aprendizagem

Os níveis do plano, e as áreas que cada um pede.

1. **Fundamentos:** entender os conceitos essenciais e fazer programas simples.
   Áreas 1 a 6.
2. **Construção:** fazer aplicações completas, ligando frontend, backend e banco de dados.
   Áreas 7, 8, 9 e 10.
3. **Autonomia:** projetar soluções, decidir, testar, publicar e manter.
   Áreas 11 a 15.
4. **Maturidade técnica:** arquitetura, segurança avançada, desempenho, escala e problemas complexos.
   Áreas 16 a 20.

Git (3) e redes (4) atravessam todos os níveis: começam cedo e se aprofundam aos poucos.

## Como saber que uma área está "praticada"

Uma área passa para 🟩 quando eu consigo, sem tutorial:

- explicar os conceitos principais com minhas palavras;
- usar a área num projeto deste repositório;
- investigar e corrigir um erro relacionado a ela;
- justificar por que escolhi aquela solução.

## Organização do repositório

Cada pasta reúne anotações e exercícios de um grupo de áreas do mapa.

| Pasta | Áreas do mapa |
| --- | --- |
| [`fundamentos/`](fundamentos/) | 1, 5 |
| [`linguagens/`](linguagens/) | 2 |
| [`sistemas-e-redes/`](sistemas-e-redes/) | 4 |
| [`poo-e-design/`](poo-e-design/) | 6, 17 |
| [`frontend/`](frontend/) | 7 |
| [`banco-de-dados/`](banco-de-dados/) | 8, 10, 16 |
| [`backend/`](backend/) | 9 |
| [`testes/`](testes/) | 11 |
| [`seguranca/`](seguranca/) | 12 |
| [`devops/`](devops/) | 3, 13, 14, 15, 18, 19 |
| [`projetos/`](projetos/) | projetos práticos que juntam várias áreas; também é onde a área 20 acontece |
| [`notas/`](notas/) | revisões, avaliações e acompanhamento da rotina de estudos |
