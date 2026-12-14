# Exercícios de Classes, Métodos e Entrada de Dados em Java (FIAP)

Repositório com exercícios práticos de **Programação Orientada a Objetos (POO)** em Java, divididos entre modelos de negócio (`bean`) e classes de execução/teste (`main`). O projeto aborda modelagem de objetos do cotidiano (`ArCondicionado` e `Televisor`), regras de cálculo financeiro (`FolhaDePagamento`), testes estáticos (*mock*) e leitura interativa via console (`Scanner`).

---

## 📁 Estrutura do Projeto

```text
src/
└── br/com/fiap/
    ├── bean/                         # Classes de modelo (atributos e regras de cálculo)
    │   ├── ArCondicionado.java
    │   ├── FolhaDePagamento.java
    │   └── Televisor.java
    └── main/                         # Classes executáveis para testes e interação
        ├── Main.java
        ├── MainFolha.java
        └── MainScanner.java
