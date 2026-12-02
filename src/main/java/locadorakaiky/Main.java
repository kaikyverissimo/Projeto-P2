package locadorakaiky;

import java.util.Scanner;

import locadorakaiky.locacoes.Locacao;
import locadorakaiky.sistema.SistemaLocacao;
import locadorakaiky.usuarios.Cliente;
import locadorakaiky.veiculos.Carro;
import locadorakaiky.veiculos.Moto;
import locadorakaiky.veiculos.Veiculo;

public class Main {

    public static void main(String[] args) {

        System.out.println(
                "Sistema Locadora Kaiky");

        SistemaLocacao sistema =
                new SistemaLocacao();

        Scanner scanner =
                new Scanner(System.in);

        int opcao = -1;

        while (opcao != 0) {

            mostrarMenu();

            opcao =
                    lerInt(
                            scanner,
                            "Escolha uma opção: "
                    );

            if (opcao == 1) {

                cadastrarCliente(
                        sistema,
                        scanner
                );

            } else if (opcao == 2) {

                cadastrarVeiculo(
                        sistema,
                        scanner
                );

            } else if (opcao == 3) {

                listarVeiculos(sistema);

            } else if (opcao == 4) {

                listarVeiculosDisponiveis(
                        sistema
                );

            } else if (opcao == 5) {

                consultarVeiculo(
                        sistema,
                        scanner
                );

            } else if (opcao == 6) {

                registrarLocacao(
                        sistema,
                        scanner
                );

            } else if (opcao == 7) {

                devolverVeiculo(
                        sistema,
                        scanner
                );

            } else if (opcao == 8) {

                consultarLocacoes(
                        sistema
                );

            } else if (opcao != 0) {

                System.out.println(
                        "Opção inválida!");
            }
        }

        System.out.println(
                "Sistema encerrado.");

        scanner.close();
    }

    private static void mostrarMenu() {

        System.out.println();
        System.out.println("===== MENU =====");
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Cadastrar veículo");
        System.out.println("3 - Listar todos os veículos");
        System.out.println("4 - Listar veículos disponíveis");
        System.out.println("5 - Consultar veículo por placa");
        System.out.println("6 - Registrar locação");
        System.out.println("7 - Devolver veículo");
        System.out.println("8 - Consultar locações");
        System.out.println("0 - Sair");
    }

    private static void cadastrarCliente(
            SistemaLocacao sistema,
            Scanner scanner) {

        System.out.println(
                "\n--- Cadastro de cliente ---");

        String nome =
                lerTexto(scanner, "Nome: ");

        String cpf =
                lerTexto(scanner, "CPF: ");

        String telefone =
                lerTexto(scanner, "Telefone: ");

        String email =
                lerTexto(scanner, "E-mail: ");

        int id =
                sistema.listarClientes().size() + 1;

        try {

            sistema.cadastrarCliente(
                    new Cliente(
                            nome,
                            cpf,
                            telefone,
                            email,
                            id
                    )
            );

        } catch (Exception e) {

            System.out.println(
                    "Cadastro recusado: "
                    + e.getMessage());
        }
    }

    private static void cadastrarVeiculo(
            SistemaLocacao sistema,
            Scanner scanner) {

        System.out.println(
                "\n--- Cadastro de veículo ---");

        int tipo =
                lerInt(
                        scanner,
                        "Tipo (1 - Carro, 2 - Moto): "
                );

        if (tipo != 1 && tipo != 2) {

            System.out.println(
                    "Tipo inválido!");

            return;
        }

        String marca =
                lerTexto(scanner, "Marca: ");

        String modelo =
                lerTexto(scanner, "Modelo: ");

        String placa =
                lerTexto(scanner, "Placa: ");

        int ano =
                lerInt(scanner, "Ano: ");

        double valorDiaria =
                lerDouble(
                        scanner,
                        "Valor da diária: "
                );

        try {

            if (tipo == 1) {

                sistema.cadastrarVeiculo(
                        new Carro(
                                marca,
                                modelo,
                                placa,
                                ano,
                                valorDiaria
                        )
                );

            } else {

                sistema.cadastrarVeiculo(
                        new Moto(
                                marca,
                                modelo,
                                placa,
                                ano,
                                valorDiaria
                        )
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Cadastro recusado: "
                    + e.getMessage());
        }
    }

    private static void listarVeiculos(
            SistemaLocacao sistema) {

        System.out.println(
                "\n--- Todos os veículos ---");

        if (sistema.listarVeiculos().isEmpty()) {

            System.out.println(
                    "Nenhum veículo cadastrado.");
        }

        for (Veiculo v :
                sistema.listarVeiculos()) {

            System.out.println(v);
        }
    }

    private static void listarVeiculosDisponiveis(
            SistemaLocacao sistema) {

        System.out.println(
                "\n--- Veículos disponíveis ---");

        if (sistema.listarVeiculosDisponiveis()
                .isEmpty()) {

            System.out.println(
                    "Nenhum veículo disponível.");
        }

        for (Veiculo v :
                sistema.listarVeiculosDisponiveis()) {

            System.out.println(v);
        }
    }

    private static void consultarVeiculo(
            SistemaLocacao sistema,
            Scanner scanner) {

        System.out.println(
                "\n--- Consulta por placa ---");

        String placa =
                lerTexto(
                        scanner,
                        "Placa: "
                );

        try {

            System.out.println(
                    sistema.buscarVeiculoPorPlaca(
                            placa
                    )
            );

        } catch (Exception e) {

            System.out.println(
                    "Consulta recusada: "
                    + e.getMessage());
        }
    }

    private static void registrarLocacao(
            SistemaLocacao sistema,
            Scanner scanner) {

        System.out.println(
                "\n--- Registro de locação ---");

        String cpf =
                lerTexto(
                        scanner,
                        "CPF do cliente: "
                );

        String placa =
                lerTexto(
                        scanner,
                        "Placa do veículo: "
                );

        int dias =
                lerInt(
                        scanner,
                        "Quantidade de dias: "
                );

        try {

            Locacao locacao =
                    sistema.locar(
                            cpf,
                            placa,
                            dias
                    );

            System.out.println(
                    "Locação registrada: "
                    + locacao
            );

        } catch (Exception e) {

            System.out.println(
                    "Locação recusada: "
                    + e.getMessage());
        }
    }

    private static void devolverVeiculo(
            SistemaLocacao sistema,
            Scanner scanner) {

        System.out.println(
                "\n--- Devolução ---");

        String placa =
                lerTexto(
                        scanner,
                        "Placa do veículo: "
                );

        try {

            Locacao locacao =
                    sistema.devolver(placa);

            System.out.println(
                    "Devolução registrada: "
                    + locacao
            );

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());
        }
    }

    private static void consultarLocacoes(
            SistemaLocacao sistema) {

        System.out.println(
                "\n--- Locações ---");

        if (sistema.listarLocacoes().isEmpty()) {

            System.out.println(
                    "Nenhuma locação registrada.");
        }

        for (Locacao l :
                sistema.listarLocacoes()) {

            System.out.println(l);
        }
    }

    private static String lerTexto(
            Scanner scanner,
            String mensagem) {

        System.out.print(mensagem);

        return scanner.nextLine().trim();
    }

    private static int lerInt(
            Scanner scanner,
            String mensagem) {

        while (true) {

            try {

                return Integer.parseInt(
                        lerTexto(
                                scanner,
                                mensagem
                        )
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Valor inválido. Digite um número inteiro.");
            }
        }
    }

    private static double lerDouble(
            Scanner scanner,
            String mensagem) {

        while (true) {

            try {

                return Double.parseDouble(
                        lerTexto(
                                scanner,
                                mensagem
                        ).replace(",", ".")
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Valor inválido. Digite um número.");
            }
        }
    }
}