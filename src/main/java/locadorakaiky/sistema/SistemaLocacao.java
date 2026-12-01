package locadorakaiky.sistema;

import java.util.ArrayList;

import locadorakaiky.usuarios.Cliente;
import locadorakaiky.veiculos.Veiculo;

public class SistemaLocacao {

    private ArrayList<Cliente> clientes;
    private ArrayList<Veiculo> veiculos;

    public SistemaLocacao() {
        clientes = new ArrayList<>();
        veiculos = new ArrayList<>();
    }

    public void cadastrarCliente(Cliente cliente) {

        for (Cliente c : clientes) {
            if (c.getCpf().equals(cliente.getCpf())) {
                System.out.println("CPF já cadastrado!!!");
                return;
            }
        }

        clientes.add(cliente);
        System.out.println("Cliente cadastrado!!");
    }

    public void cadastrarVeiculo(Veiculo veiculo) {

        for (Veiculo v : veiculos) {
            if (v.getPlaca().equals(veiculo.getPlaca())) {
                System.out.println("Veículo já cadastrado!!");
                return;
            }
        }

        veiculos.add(veiculo);
        System.out.println("Veículo cadastrado!!!");
    }
}