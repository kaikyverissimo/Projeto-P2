# Sistema de Locação de Veículos

**Universidade de Pernambuco — Campus Garanhuns**  
**Curso:** Licenciatura em Computação  
**Disciplina:** Programação II — 2026.2  
**Professor:** Victor Ferreira  
**Grupo:** Grupo 5

> Repositório-modelo. Substitua os campos entre colchetes, registre as decisões reais do grupo e implemente o projeto. Este modelo não contém a solução do sistema.

## 1. Identificação e prazos

| Marco | Prazo | Entrega esperada |
|---|---|---|
| Divulgação do GitHub | **23/11/2026** | Repositório público, integrantes identificados, README inicial, estrutura e commit de desenvolvimento |
| Entrega definitiva | **02/12/2026, até 23h59** | Código, documentação e tag `entrega-2026-12-02` |
| Apresentação | **07/12/2026** | Demonstração, explicação técnica e arguição individual |

**Link do repositório:** https://github.com/kaikyverissimo/Projeto-P2  
**Commit da entrega (hash):** `[preencher após a entrega]`  
**Tag da entrega:** `entrega-2026-12-02`

## 2. Objetivo

Desenvolver uma aplicação Java para cadastrar clientes e veículos, registrar locações e devoluções, consultar informações e calcular valores conforme regras específicas para carros e motocicletas. O sistema deve demonstrar classes, encapsulamento, herança, abstração, polimorfismo, interfaces e tratamento de exceções.

## 3. Equipe, responsabilidades e contribuições

O preenchimento desta seção é **obrigatório**. Cada integrante deve aparecer com seu usuário real do GitHub. Até **23/11**, preencher a coluna *Responsabilidades planejadas*. Até **02/12**, atualizar *Entregas realizadas* e indicar evidências verificáveis no histórico. É possível revisar a distribuição de tarefas ao longo do trabalho, registrando as mudanças.

| Integrante | GitHub | Responsabilidades planejadas | Entregas efetivamente realizadas | Evidências (commits/PRs) |
|---|---|---|---|---|
| Kaiky Veríssimo Ferreira | https://github.com/kaikyverissimo | RF 1-7 | Estruturação e integração do sistema de locação; implementação e organização das funcionalidades de gerenciamento do sistema e integração das classes. | `[commit/PR da contribuição]` |
| Kleber Lourenço Ferreira Machado | https://github.com/klferreiraM | RF 3-4 | Implementação das funcionalidades de consulta de veículos e registro de locações, incluindo validações de disponibilidade e quantidade de dias. | `[commit/PR da contribuição]` |
| Isaque Alves Pereira | https://github.com/isaquealves-glitch | RF 6 | Implementação/participação na funcionalidade de encerramento e devolução de locações. | `[commit/PR da contribuição]` |
| Antônio Emanuel Silva Rodrigues | https://github.com/AntonioEmanuel | RF 1-2 | Implementação do cadastro de clientes e veículos, incluindo validação de CPF e placa duplicados. | `[commit/PR da contribuição]` |
| Arthur | https://github.com/arthurstenorio-tech | RF 5 | Implementação das regras de cálculo polimórfico dos valores de locação para carros e motocicletas. | `[commit/PR da contribuição]` |

> Ajuste a quantidade de linhas ao número real de integrantes. **Planejamento não equivale a comprovação de autoria.** A avaliação individual considerará as alterações efetivas e a capacidade de explicá-las. A distribuição acima é apenas ilustrativa; não há obrigação de manter essas atribuições.

### 3.1 Registro de decisões e redistribuição de tarefas

| Data | Decisão ou redistribuição | Responsáveis | Evidência |
|---|---|---|---|
| 23/11/2026 | Definição inicial da divisão dos requisitos funcionais entre os integrantes do grupo. | @kaikyverissimo, @klferreiraM, @isaquealves-glitch, @AntonioEmanuel, @arthurstenorio-tech | `[commit/PR referente à divisão]` |
| 28/11/2026 | Implementação das classes relacionadas ao cadastro de clientes e veículos. | @AntonioEmanuel | `[commit referente às classes Cliente, Veiculo, Carro e Moto]` |
| 30/11/2026 | Implementação e organização do gerenciamento geral do sistema de locação. | @kaikyverissimo | `[commit referente ao SistemaLocacao]` |
| 01/12/2026 | Implementação e organização das funcionalidades de consulta e locação. | @klferreiraM | `[commit referente à ConsultaVeiculoService e LocacaoService]` |
| 01/12/2026 | Revisão das funcionalidades existentes e identificação das pendências relacionadas à devolução e consulta de locações. | Grupo 5 | `[commit/PR da revisão]` |

## 4. Funcionalidades obrigatórias

Atualizar o status somente após implementar e verificar cada requisito.

- [x] **RF01** — Cadastro de carros e motocicletas sem placa duplicada.
- [x] **RF02** — Cadastro de clientes com identificador único e CPF sem duplicidade.
- [x] **RF03** — Listagem e consulta de veículos por placa e disponibilidade.
- [x] **RF04** — Registro de locação com cliente, veículo disponível e dias válidos.
- [x] **RF05** — Cálculo polimórfico: carro (diária × dias + R$ 40,00); motocicleta (diária × dias, com 10% de desconto a partir de sete dias).
- [ ] **RF06** — Devolução e liberação do veículo.
- [ ] **RF07** — Consulta de locações com valor e situação.

### 4.1 Conceitos de POO a demonstrar

- [x] Classes, objetos, métodos e construtores.
- [x] Encapsulamento, validação de estado e uso pertinente de `this`.
- [x] Herança entre tipos de veículos.
- [x] Classe abstrata e método abstrato.
- [x] Sobrescrita e polimorfismo em operação efetiva.
- [ ] Interface Java declarada com `interface` e implementada com `implements`.
- [x] Tratamento de exceções com `try`, `catch`, `throw` e exceção personalizada.

## 5. Funcionalidades bônus (opcionais)

- [ ] **Banco de dados (+0,5)**: integração funcional com banco relacional, armazenamento e recuperação dos registros, persistência entre execuções e instruções de configuração.
- [ ] **Interface gráfica (+0,5)**: telas funcionais integradas a cadastro, consulta, locação e devolução.

**Observação:** a interface Java exigida no código é diferente da interface gráfica bônus. Os bônus são independentes e a nota total é limitada a 10,0.

## 6. Tecnologias e organização

| Item | Escolha do grupo |
|---|---|
| Versão do JDK | Java `[informar versão utilizada]` |
| IDE | `[informar IDE utilizada]` |
| Organização de pacotes | Organização por responsabilidade |
| Biblioteca ou gerenciador de dependências (se houver) | Não utilizado |
| Banco de dados (se houver) | Não utilizado |
| Interface gráfica (se houver) | Não utilizada |

Estrutura proposta (pode ser adaptada):

```text
.
├── README.md
├── src/
│   └── locadorakaiky/
│       ├── Main.java
│       ├── consulta/
│       │   └── ConsultaVeiculoService.java
│       ├── excecoes/
│       │   ├── DiasInvalidosException.java
│       │   ├── VeiculoIndisponivelException.java
│       │   └── VeiculoNaoEncontradoException.java
│       ├── locacoes/
│       │   ├── Locacao.java
│       │   └── LocacaoService.java
│       ├── sistema/
│       │   └── SistemaLocacao.java
│       ├── usuarios/
│       │   └── Cliente.java
│       └── veiculos/
│           ├── Carro.java
│           ├── Moto.java
│           └── Veiculo.java
├── docs/
└── database/
```

## 7. Como compilar e executar

**Pré-requisitos:** Java JDK instalado e uma IDE compatível com projetos Java.

**Passo 1:** Importar o projeto na IDE e verificar a estrutura do pacote `locadorakaiky`.

**Passo 2:** Compilar o projeto utilizando a opção de compilação da IDE ou o compilador Java.

**Passo 3:** Executar a classe `Main`, localizada no pacote `locadorakaiky`.

Atualmente, a classe `Main` apresenta a mensagem inicial do sistema. A integração de todas as funcionalidades ao fluxo principal de execução ainda está em desenvolvimento.

> Antes da entrega, substitua esta seção por instruções que outra pessoa consiga reproduzir. Não inclua senhas nem dados reais de clientes.

## 8. Casos de teste e limitações

Os cenários e resultados estão em [`docs/CASOS_DE_TESTE.md`](docs/CASOS_DE_TESTE.md).

**Limitações conhecidas:**

- A funcionalidade de devolução ainda precisa liberar o veículo para novas locações.
- A consulta específica das locações ainda precisa ser implementada.
- A classe `Main` ainda não apresenta um fluxo completo de utilização do sistema.
- Não há banco de dados ou persistência entre execuções.
- Não há interface gráfica.
- Ainda não foi implementada uma interface Java utilizando `interface` e `implements`.

## 9. Histórico de colaboração

Padrão obrigatório sugerido para as mensagens: **Conventional Commits**, detalhado em [`CONTRIBUTING.md`](CONTRIBUTING.md).

```text
feat(veiculos): implementa cadastro com validacao de placa
feat(clientes): implementa cadastro com validacao de cpf
feat(consulta): implementa consulta de veiculos
feat(locacao): implementa registro de locacao
feat(calculo): implementa calculo polimorfico
fix(locacao): impede locacao de veiculo indisponivel
docs(readme): registra responsabilidades e instrucoes de execucao
refactor(calculo): separa regras de carros e motos
test(locacao): adiciona verificacao de dias invalidos
```

**Atenção:** a quantidade de commits não equivale, por si só, à contribuição. Serão examinadas a relevância das mudanças e a atribuição correta dos autores. Evitar reescrever o histórico de contribuições, especialmente após a entrega.

## 10. Versão final da avaliação

Ao concluir o trabalho, criar a tag sobre o commit da versão avaliada:

```bash
git tag entrega-2026-12-02
git push origin entrega-2026-12-02
git rev-parse HEAD
```

Registrar no início deste README o hash produzido pelo último comando. A tag deverá apontar para o código efetivamente entregue até **02/12/2026, 23h59**.

---

**Referências de convenções:** [Conventional Commits 1.0.0](https://www.conventionalcommits.org/pt-br/v1.0.0/) · [Documentação do GitHub](https://docs.github.com/)