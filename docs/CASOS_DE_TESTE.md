# Casos de verificação funcional

Registrar dados fictícios, procedimento, resultado esperado, resultado observado e situação. Abaixo estão os casos utilizados para verificar o funcionamento das principais funcionalidades do sistema.

| ID | Cenário | Resultado esperado | Resultado observado | Situação |
|---|---|---|---|---|
| CT01 | Cadastrar veículo com placa inédita | Cadastro aceito | O veículo foi cadastrado com sucesso e passou a constar na lista de veículos cadastrados. | **Aprovado** |
| CT02 | Cadastrar dois veículos com mesma placa | Segunda tentativa recusada | A segunda tentativa de cadastro utilizando uma placa já cadastrada foi recusada pelo sistema. | **Aprovado** |
| CT03 | Locar carro por 2 dias com diária de R$ 100 | Total de R$ 240 | A locação foi realizada e o valor total calculado foi de **R$ 240,00**, considerando R$ 200,00 referentes às diárias e R$ 40,00 de taxa. | **Aprovado** |
| CT04 | Locar motocicleta por 7 dias com diária de R$ 100 | Total de R$ 630 | A locação foi realizada com valor total de **R$ 630,00**, aplicando o desconto de 10% previsto para locações de 7 dias ou mais. | **Aprovado** |
| CT05 | Locar veículo já indisponível | Operação recusada e estado preservado | A tentativa de realizar uma nova locação para um veículo indisponível foi recusada, mantendo o veículo como indisponível. | **Aprovado** |
| CT06 | Informar 0 dias para locação | Operação recusada com mensagem clara | A operação foi recusada e o sistema informou que a quantidade de dias para locação é inválida. | **Aprovado** |
| CT07 | Devolver veículo de locação ativa | Locação encerrada e veículo disponível | A devolução foi realizada com sucesso, a locação foi encerrada e o veículo voltou a ficar disponível para uma nova locação. | **Aprovado** |
| CT08 | Devolver veículo sem locação ativa | Operação recusada | A tentativa de devolução foi recusada porque não havia uma locação ativa associada ao veículo informado. | **Aprovado** |
| CT09 | Reiniciar aplicativo após cadastrar dados (somente bônus JDBC) | Dados persistidos recuperados | O teste não foi realizado, pois a persistência de dados utilizando JDBC não foi implementada nesta versão do sistema. | **Não aplicável** |

**Observação:** os valores indicados em CT03 e CT04 são dados fictícios de teste que aplicam as fórmulas do enunciado.