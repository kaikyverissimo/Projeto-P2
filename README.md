# Sistema de Locação de Veículos

Universidade de Pernambuco — Campus Garanhuns  
Curso: Licenciatura em Computação  
Disciplina: Programação II — 2026.2  
Professor: Victor Ferreira  
Grupo: Grupo 5

## 1. Identificação e prazos

| Marco | Prazo | Entrega esperada |
|---|---|---|
| Divulgação do GitHub | 23/11/2026 | Repositório público, integrantes identificados, README inicial, estrutura e commit de desenvolvimento |
| Entrega definitiva | 02/12/2026, até 23h59 | Código, documentação e tag `entrega-2026-12-02` |
| Apresentação | 07/12/2026 | Demonstração, explicação técnica e arguição individual |

Link do repositório: https://github.com/kaikyverissimo/Projeto-P2

Commit da entrega (hash): `[preencher após a entrega]`

Tag da entrega: `entrega-2026-12-02`

## 2. Objetivo

Desenvolver uma aplicação Java para cadastrar clientes e veículos, registrar locações e devoluções, consultar informações e calcular valores conforme regras específicas para carros e motocicletas. O sistema demonstra classes, encapsulamento, herança, abstração, polimorfismo, interfaces e tratamento de exceções.

## 3. Equipe, responsabilidades e contribuições

| Integrante | GitHub | Responsabilidades planejadas | Entregas efetivamente realizadas | Evidências |
|---|---|---|---|---|
| Kaiky Veríssimo Ferreira | @kaikyverissimo | RF01 a RF07 | Desenvolvimento e integração das funcionalidades do sistema, incluindo menu principal e integração dos serviços. | Commits e histórico do repositório |
| Kleber Lourenço Ferreira Machado | @klferreiraM | RF03 e RF04 | Desenvolvimento das funcionalidades relacionadas à consulta de veículos e registro de locações. | Commits e histórico do repositório |
| Isaque Alves Pereira | @isaquealves-glitch | RF06 | Desenvolvimento da funcionalidade de devolução de veículos. | Commits e histórico do repositório |
| Antônio Emanuel Silva Rodrigues | @AntonioEmanuel | RF01 e RF02 | Implementação dos requisitos RF01 e RF02, criação das classes Carro e Moto e realização de correções relacionadas às funcionalidades de veículos. | `2e9a966`, `054260e`, `3eb8958`, `00a2bc3` |
| Arthur | @arthurstenorio-tech | RF05 | Desenvolvimento das regras de cálculo específicas para carros e motocicletas. | Commits e histórico do repositório |

### 3.1 Registro de decisões e redistribuição de tarefas

| Data | Decisão ou redistribuição | Responsáveis | Evidência |
|---|---|---|---|
| 23/11/2026 | Definição das responsabilidades iniciais entre os integrantes do grupo. | @kaikyverissimo, @klferreiraM, @isaquealves-glitch, @AntonioEmanuel, @arthurstenorio-tech | README inicial |
| 02/12/2026 | Atualização das responsabilidades conforme as atividades efetivamente realizadas durante o desenvolvimento. | Todos os integrantes | Histórico de commits |

## 4. Funcionalidades obrigatórias

- [x] RF01 — Cadastro de carros e motocicletas sem placa duplicada.
- [x] RF02 — Cadastro de clientes com identificador único e CPF sem duplicidade.
- [x] RF03 — Listagem e consulta de veículos por placa e disponibilidade.
- [x] RF04 — Registro de locação com cliente, veículo disponível e dias válidos.
- [x] RF05 — Cálculo polimórfico: carro (diária × dias + R$ 40,00); motocicleta (diária × dias, com 10% de desconto a partir de sete dias).
- [x] RF06 — Devolução e liberação do veículo.
- [x] RF07 — Consulta de locações com valor e situação.

### 4.1 Conceitos de POO demonstrados

- [x] Classes, objetos, métodos e construtores.
- [x] Encapsulamento, validação de estado e uso pertinente de `this`.
- [x] Herança entre tipos de veículos.
- [x] Classe abstrata e método abstrato.
- [x] Sobrescrita e polimorfismo em operação efetiva.
- [x] Interface Java declarada com `interface` e implementada com `implements`.
- [x] Tratamento de exceções com `try`, `catch`, `throw` e exceção personalizada.

## 5. Funcionalidades bônus

- [ ] Banco de dados (+0,5): não implementado.
- [ ] Interface gráfica (+0,5): não implementada.

O sistema utiliza uma interface de interação pelo terminal/console. Essa interface não corresponde à interface gráfica prevista como bônus.

## 6. Tecnologias e organização

| Item | Escolha do grupo |
|---|---|
| Versão do JDK | Java |
| IDE | Visual Studio Code |
| Organização de pacotes | `locadorakaiky` e subpacotes |
| Biblioteca ou gerenciador de dependências | Não utilizado |
| Banco de dados | Não utilizado |
| Interface gráfica | Não utilizada |

Estrutura principal:

```text
.
├── README.md
├── CONTRIBUTING.md
├── .gitignore
├── src/
│   └── main/
│       └── java/
│           └── locadorakaiky/
│               ├── Main.java
│               ├── Demonstracao.java
│               ├── consulta/
│               ├── devolucao/
│               ├── excecoes/
│               ├── locacoes/
│               ├── sistema/
│               ├── usuarios/
│               └── veiculos/
└── docs/
```

## 7. Como compilar e executar

Pré-requisitos:

- Java JDK instalado;
- IDE ou terminal configurado para execução de projetos Java.

Para executar pela IDE, abrir o projeto e executar a classe `Main`.

A aplicação apresenta um menu no terminal com as seguintes opções:

```text
1 - Cadastrar cliente
2 - Cadastrar veículo
3 - Listar todos os veículos
4 - Listar veículos disponíveis
5 - Consultar veículo por placa
6 - Registrar locação
7 - Devolver veículo
8 - Consultar locações
0 - Sair
```

Também existe a classe `Demonstracao`, utilizada para verificar diferentes cenários do sistema, incluindo cadastro, duplicidade, consulta, locação e devolução.

## 8. Casos de teste e limitações

Foram realizados testes envolvendo:

- cadastro de clientes;
- tentativa de cadastro de CPF duplicado;
- cadastro de veículos;
- tentativa de cadastro de placa duplicada;
- consulta de veículos por placa;
- listagem de veículos disponíveis;
- registro de locação;
- tentativa de locação de veículo indisponível;
- tentativa de locação com quantidade de dias inválida;
- consulta de locações;
- devolução de veículo;
- tentativa de devolução sem locação ativa;
- cálculo de valores para carros e motocicletas;
- aplicação do desconto para locações de motocicletas a partir de sete dias.

Limitações conhecidas:

- O sistema não possui persistência em banco de dados.
- Os dados cadastrados são mantidos apenas durante a execução do programa.
- Não foi implementada interface gráfica.

## 9. Histórico de colaboração

O projeto utiliza mensagens de commit para registrar o desenvolvimento e as correções realizadas.

Principais commits relacionados à contribuição de Antônio Emanuel Silva Rodrigues:

- `2e9a966` — Implementação dos requisitos funcionais RF01 e RF02, referentes ao cadastro de veículos e clientes.
- `054260e` — Criação das classes filhas `Moto` e `Carro`.
- `3eb8958` — Correção da lógica de listagem de veículos por disponibilidade.
- `0f794e8` — Correção de lógica.
- `79d79e7` — Correção dos imports no arquivo de devolução.
- `00a2bc3` — Correção na classe filha `Carro`.
- `548e7a5` — Início do preenchimento do README.

As alterações acima constituem evidências do desenvolvimento individual realizado no projeto, especialmente nos requisitos RF01 e RF02.

## 10. Versão final da avaliação

Ao concluir o trabalho, criar a tag sobre o commit da versão avaliada:

```bash
git tag entrega-2026-12-02
git push origin entrega-2026-12-02
git rev-parse HEAD
```

Registrar no início deste README o hash produzido pelo último comando.

A tag deverá apontar para o código efetivamente entregue até 02/12/2026, 23h59.