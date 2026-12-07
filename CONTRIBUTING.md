# Guia de colaboração e versionamento

**Disciplina:** Programação II — 2026.2  
**Projeto:** Sistema de Locação de Veículos

Este documento apresenta as práticas de colaboração e versionamento utilizadas durante o desenvolvimento do projeto, tendo como referência o uso do Git e GitHub e a convenção de commits adotada pelo grupo.

## 1. Identificação de autoria

Cada integrante realizou seus commits utilizando sua própria identidade configurada no Git, permitindo identificar as contribuições realizadas durante o desenvolvimento.

Foram utilizadas contas individuais do GitHub, mantendo a autoria dos commits e permitindo o acompanhamento do histórico de desenvolvimento do projeto.

## 2. Convenção adotada: Conventional Commits

O grupo utilizou uma convenção baseada no padrão Conventional Commits, utilizando tipos que identificam o objetivo de cada alteração.

Formato:

```text
tipo(escopo-opcional): descricao curta
```

Os principais tipos utilizados foram:

| Tipo | Utilização |
|---|---|
| `feat` | Implementação de uma nova funcionalidade |
| `fix` | Correção de um erro ou comportamento |
| `docs` | Alterações na documentação |
| `refactor` | Reorganização do código sem alteração da funcionalidade |
| `test` | Inclusão ou alteração de testes |
| `chore` | Alterações de manutenção do projeto |

Durante o desenvolvimento foram utilizados commits descritivos, como:

```text
feat(devolucao): implementa devolucao de veiculo
```

e:

```text
Create Devolucao.java
```

## 3. Organização das alterações

As alterações foram registradas por meio de commits no Git, permitindo acompanhar a evolução do projeto.

O grupo utilizou o `git status` para verificar o estado dos arquivos e realizou o envio das alterações para o repositório remoto do GitHub.

Também foi utilizada a organização por branches para algumas funcionalidades, permitindo desenvolver determinadas partes do sistema separadamente antes de integrá-las ao projeto.

## 4. Branches e revisão

Durante o desenvolvimento foram utilizadas branches específicas para funcionalidades do sistema.

Entre as branches utilizadas estão:

```text
main
devolucao
feat/devolucao-consulta
```

A branch `main` foi utilizada como referência principal do projeto, enquanto branches específicas foram utilizadas para o desenvolvimento das funcionalidades relacionadas à devolução.

Como evidência do desenvolvimento, foram registrados commits como:

```text
a0323f3 - Create Devolucao.java
23f4dd5 - feat(devolucao): implementa devolucao de veiculo
```

Esses registros permitem identificar as alterações realizadas durante o desenvolvimento da funcionalidade de devolução.

## 5. Responsabilidades e evidências

As responsabilidades do projeto foram distribuídas entre os integrantes do grupo de acordo com os requisitos funcionais e as demais funcionalidades do sistema. Cada integrante ficou responsável pela implementação de determinadas partes do projeto, além de colaborar com a integração, correção, testes e organização do código.

As alterações realizadas durante o desenvolvimento foram registradas utilizando Git e GitHub, permitindo acompanhar a evolução do projeto e utilizar os commits como evidências das contribuições realizadas.

### 5.1 Distribuição das responsabilidades

| Requisito/Funcionalidade | Responsável | Evidência (commit) | Situação |
|---|---|---|---|
| RF01 | Antonio | `1518c01` | Implementado |
| RF02 | Antonio | `1518c01` | Implementado |
| RF03 | Kleber | `[commit]` | Implementado |
| RF04 | Kleber | `[commit]` | Implementado |
| RF05 | Arthur | `b85602c` | Implementado |
| RF06 | Arthur | `b85602c` | Implementado |
| RF07 | Kayke | `[commit]` | Implementado |
| Validações e exceções | Isaque | `d6acbece`, `8af874c9`, `0478c0fc`, `fa1ee684` | Implementado |

### 5.2 Responsabilidades individuais

**Antonio — RF01 e RF02**

Responsável pela implementação dos requisitos funcionais RF01 e RF02, incluindo o desenvolvimento das funcionalidades, aplicação das regras de negócio, validações necessárias e integração com as demais partes do sistema.

**Kleber — RF03 e RF04**

Responsável pela implementação dos requisitos funcionais RF03 e RF04, realizando o desenvolvimento das funcionalidades correspondentes, suas regras de negócio e integração com o sistema.

**Arthur — RF05 e RF06**

Responsável pela implementação dos requisitos funcionais RF05 e RF06, incluindo o desenvolvimento das funcionalidades, aplicação das regras de negócio e integração com as demais partes do projeto.

**Kayke — RF07**

Responsável pela implementação do requisito funcional RF07, realizando o desenvolvimento da funcionalidade correspondente e sua integração ao sistema.

**Isaque — Validações e exceções**

Responsável pela criação e implementação das exceções personalizadas e das validações utilizadas pelo sistema, contribuindo para o tratamento de erros e aplicação das regras de negócio.

### 5.3 Evidências de versionamento

O histórico do Git foi utilizado para registrar e acompanhar as contribuições realizadas pelos integrantes durante o desenvolvimento.

As principais evidências registradas no histórico incluem:

- RF01: `1518c01`
- RF02: `1518c01`
- RF03: `[commit]`
- RF04: `[commit]`
- RF05: `[commit]`
- RF06: `[commit]`
- RF07: `[commit]`
- Validações e exceções: `d6acbece`
- Validações e exceções: `8af874c9`
- Validações e exceções: `0478c0fc`
- Validações e exceções: `fa1ee684`

Os commits permitem rastrear as alterações realizadas no projeto e servem como evidência das contribuições dos integrantes.

### 5.4 Integração e colaboração

Apesar da divisão dos requisitos entre os integrantes, o desenvolvimento foi realizado de forma colaborativa. As funcionalidades foram integradas ao projeto principal, sendo realizados ajustes, correções e testes necessários para garantir o funcionamento conjunto do sistema.

Além da implementação dos requisitos, os integrantes também contribuíram para a organização do código, correção de erros, documentação e preparação da entrega final.

### 5.5 Repositório e entrega

**Repositório público:**  
https://github.com/kaikyverissimo/Projeto-P2

**Tag da entrega final:**

```text
entrega-2026-12-02
```

O histórico de commits do repositório constitui a principal evidência das contribuições realizadas pelos integrantes durante o desenvolvimento do projeto.

## 6. Marco de entrega

- Até **23/11/2026**: disponibilização do repositório público, identificação da equipe e início do histórico de desenvolvimento.
- Até **02/12/2026, 23h59**: conclusão do projeto, atualização da documentação e identificação da versão final por meio da tag `entrega-2026-12-02`.
- Em **07/12/2026**: apresentação da aplicação e explicação das contribuições realizadas pelos integrantes.

A versão final do projeto foi identificada pela tag:

```text
entrega-2026-12-02
```

## 7. Referência

[Conventional Commits, especificação 1.0.0](https://www.conventionalcommits.org/pt-br/v1.0.0/).