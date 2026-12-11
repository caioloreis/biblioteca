# Sistema de Gestão de Biblioteca Universitária — TP2

Projeto desenvolvido para a disciplina **Projeto de Bloco: Desenvolvimento BackEnd** (Instituto Infnet — Graduação em Análise e Desenvolvimento de Sistemas), por **Caio Vinicius de Souza Reis**.

O projeto realiza a modelagem UML (Diagrama de Classes, Diagramas de Sequência e Diagramas de Comunicação) e a implementação orientada a objetos em **Java 21** de um sistema standalone para gestão de acervo, membros, empréstimos, devoluções com cálculo de multa e reservas.

---

## Tecnologias Utilizadas

- **Java 21** (Amazon Corretto 21)
- **IntelliJ IDEA**
- **draw.io / Mermaid UML** (modelagem orientada a objetos)

---

## Regras de Negócio Implementadas

- **Perfis e Autenticação:** separação entre `Bibliotecario` (cadastra acervo e membros, processa empréstimos e devoluções) e `Membro` (`Aluno`, `Professor`, `Funcionario`, que consulta o acervo e solicita reservas).
- **Prazo Padrão:** empréstimos com devolução automática definida para **14 dias corridos** a partir da retirada.
- **Limite Simultâneo:** cada membro pode possuir no máximo **3 empréstimos ativos** simultaneamente.
- **Multa por Atraso:** calculada por dia corrido de atraso de forma polimórfica conforme a categoria do membro (`Aluno` R$ 2,00/dia, `Professor` R$ 1,50/dia, `Funcionario` R$ 2,00/dia).
- **Reservas:** um livro só pode ser reservado quando **todos os seus exemplares** estão emprestados no momento da solicitação, sem permitir reserva duplicada ativa para o mesmo membro.

---

## Conceitos de POO Aplicados

- **Herança e Polimorfismo:** `Usuario` (abstrata) → `Bibliotecario` e `Membro` (abstrata) → `Aluno`, `Professor` e `Funcionario` (`getPerfil()`, `getTipo()`, `getMultaPorDia()`).
- **Composição e Encapsulamento:** `Livro` compõe seus `Exemplar`es físicos; atributos encapsulados com visibilidade adequada e validação nos construtores.
- **Coleções e Arrays:** uso de `List` (`ArrayList`) para gerenciamento dinâmico do acervo, usuários, empréstimos e reservas, além de arrays tipados (`Livro[]`, `Exemplar[]`, `String[]`).
- **Tratamento de Exceções:** exceção customizada `BibliotecaException` aplicada às validações críticas de domínio e tratamento de entradas inválidas no console.

---

## Estrutura do Projeto

```text
biblioteca/
├── docs/
│   ├── biblioteca_tp2_modelagem.drawio   # Diagrama de Classes + Sequência e Comunicação (UC01–UC03)
│   ├── modelagem_uml.md                  # Versão em Markdown/Mermaid dos diagramas
│   └── relatorio_rastreabilidade.md      # Rastreabilidade entre modelo UML e código Java
├── src/
│   └── br/edu/infnet/biblioteca/
│       ├── Usuario.java
│       ├── Bibliotecario.java
│       ├── Membro.java
│       ├── Aluno.java
│       ├── Professor.java
│       ├── Funcionario.java
│       ├── Livro.java
│       ├── Exemplar.java
│       ├── Emprestimo.java
│       ├── Reserva.java
│       ├── Biblioteca.java
│       ├── BibliotecaException.java
│       └── Main.java
└── test/
    └── br/edu/infnet/biblioteca/
        └── BibliotecaTest.java
```

---

## Como Executar

### Pelo IntelliJ IDEA
1. Abra o projeto no IntelliJ IDEA com o JDK **21** configurado.
2. Execute `src/br/edu/infnet/biblioteca/Main.java` para usar o programa interativo no console.
3. Execute `test/br/edu/infnet/biblioteca/BibliotecaTest.java` (com `-ea` nas opções de VM, opcionalmente) para rodar os cenários de teste automatizados.

### Pelo Terminal
```bash
mkdir -p out/production/biblioteca out/test/biblioteca
javac -encoding UTF-8 -d out/production/biblioteca src/br/edu/infnet/biblioteca/*.java
javac -encoding UTF-8 -cp out/production/biblioteca -d out/test/biblioteca test/br/edu/infnet/biblioteca/BibliotecaTest.java

# Rodar testes
java -ea -cp out/production/biblioteca:out/test/biblioteca br.edu.infnet.biblioteca.BibliotecaTest

# Rodar programa standalone
java -cp out/production/biblioteca br.edu.infnet.biblioteca.Main
```

### Contas de Teste Pré-cadastradas no `Main`
| Perfil | Matrícula | Senha |
| :--- | :--- | :--- |
| Bibliotecário | `BIB01` | `123` |
| Aluno | `ALU01` | `123` |
| Professor | `PROF01` | `123` |
| Funcionário | `FUNC01` | `123` |
