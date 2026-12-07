# Modelagem do sistema

A modelagem abaixo representa a estrutura implementada no sistema de locação de veículos, considerando as classes, interfaces, serviços, relacionamentos e principais regras de negócio.

## Classes e responsabilidades

| Classe/interface | Papel | Atributos e métodos principais | Relacionamentos |
|---|---|---|---|
| `Main` | Executar o sistema e disponibilizar o menu interativo | `main()`, métodos de entrada e opções do menu | Utiliza `SistemaLocacao` |
| `Demonstracao` | Executar uma demonstração das funcionalidades do sistema | Métodos de demonstração das operações | Utiliza as classes e serviços do sistema |
| `SistemaLocacao` | Centralizar o gerenciamento de clientes, veículos, locações, consultas e devoluções | `cadastrarCliente()`, `cadastrarVeiculo()`, `buscarClientePorCpf()`, `buscarVeiculoPorPlaca()`, `locar()`, `devolver()`, `listarVeiculos()`, `listarLocacoes()` | Utiliza `Cliente`, `Veiculo`, `ConsultaVeiculoService`, `LocacaoService` e `DevolucaoService` |
| `Cliente` | Representar os clientes cadastrados | `id`, `nome`, `cpf`, `telefone`, `email`; validações e `temCpf()` | Associado a `Locacao` |
| `Veiculo` | Representar a estrutura comum dos veículos | `marca`, `modelo`, `placa`, `ano`, `valorDiaria`, `disponivel`; `calcularValorLocacao()` | Classe abstrata; implementa `Calculavel`; possui subclasses `Carro` e `Moto` |
| `Carro` | Representar veículos do tipo carro e calcular seu valor de locação | Construtor; `calcularValorLocacao()`; `toString()` | Herda de `Veiculo` |
| `Moto` | Representar veículos do tipo motocicleta e calcular seu valor de locação | Construtor; `calcularValorLocacao()`; `toString()` | Herda de `Veiculo` |
| `Calculavel` | Definir o contrato para cálculo do valor da locação | `calcularValorLocacao(int dias)` | Implementada por `Veiculo` |
| `Locacao` | Representar uma locação realizada | `id`, `cliente`, `veiculo`, `dias`, `valorTotal`, `dataLocacao`, `ativa`; `encerrar()` | Possui um `Cliente` e um `Veiculo` |
| `LocacaoService` | Registrar e armazenar as locações | `registrarLocacao()`, `getLocacoes()` | Utiliza `ConsultaVeiculoService`, `Locacao` e `Veiculo` |
| `ConsultaVeiculoService` | Realizar consultas e filtrar veículos | `listarTodos()`, `listarDisponiveis()`, `listarIndisponiveis()`, `buscarPorPlaca()`, `estaDisponivel()` | Mantém referência à lista de `Veiculo` |
| `DevolucaoService` | Encerrar locações e liberar veículos | `devolver()`, `buscarLocacaoAtivaPorPlaca()` | Utiliza `Locacao` e `Ve