package locadorakaiky.sistema;

import java.util.ArrayList;
import java.util.List;

import locadorakaiky.consulta.ConsultaVeiculoService;
import locadorakaiky.devolucao.DevolucaoService;
import locadorakaiky.excecoes.DiasInvalidosException;
import locadorakaiky.excecoes.RegraNegocioException;
import locadorakaiky.excecoes.VeiculoIndisponivelException;
import locadorakaiky.excecoes.VeiculoNaoEncontradoException;
import locadorakaiky.locacoes.Locacao;
import locadorakaiky.locacoes.LocacaoService;
import locadorakaiky.usuarios.Cliente;
import locadorakaiky.veiculos.Veiculo;

public class SistemaLocacao {

    private ArrayList<Cliente> clientes;
    private ArrayList<Veiculo> veiculos;

    private ConsultaVeiculoService consultaVeiculos;
    private LocacaoService locacaoService;
    private DevolucaoService devolucaoService;

    public SistemaLocacao() {

        clientes = new ArrayList<>();
        veiculos = new ArrayList<>();

        consultaVeiculos =
                new ConsultaVeiculoService(veiculos);

        locacaoService =
                new LocacaoService(consultaVeiculos);

        devolucaoService =
                new DevolucaoService(
                        locacaoService.getLocacoes()
                );
    }

    public void cadastrarCliente(
            Cliente cliente)
            throws RegraNegocioException {

        if (cliente == null) {
            throw new RegraNegocioException(
                    "Cliente inválido.");
        }

        for (Cliente c : clientes) {

            if (c.getCpf()
                    .equals(cliente.getCpf())) {

                throw new RegraNegocioException(
                        "CPF já cadastrado!!!");
            }

            if (c.getId()
                    == cliente.getId()) {

                throw new RegraNegocioException(
                        "ID de cliente já cadastrado!!!");
            }
        }

        clientes.add(cliente);

        System.out.println(
                "Cliente cadastrado!!");
    }

    public Cliente buscarClientePorCpf(
            String cpf)
            throws RegraNegocioException {

        for (Cliente c : clientes) {

            if (c.temCpf(cpf)) {
                return c;
            }
        }

        throw new RegraNegocioException(
                "Cliente não encontrado para o CPF informado.");
    }

    public List<Cliente> listarClientes() {
        return new ArrayList<>(clientes);
    }

    public void cadastrarVeiculo(
            Veiculo veiculo)
            throws RegraNegocioException {

        if (veiculo == null) {
            throw new RegraNegocioException(
                    "Veículo inválido.");
        }

        for (Veiculo v : veiculos) {

            if (v.getPlaca()
                    .equals(veiculo.getPlaca())) {

                throw new RegraNegocioException(
                        "Veículo já cadastrado!!");
            }
        }

        veiculos.add(veiculo);

        System.out.println(
                "Veículo cadastrado!!!");
    }

    public List<Veiculo> listarVeiculos() {
        return consultaVeiculos.listarTodos();
    }

    public List<Veiculo> listarVeiculosDisponiveis() {
        return consultaVeiculos.listarDisponiveis();
    }

    public List<Veiculo> listarVeiculosIndisponiveis() {
        return consultaVeiculos.listarIndisponiveis();
    }

    public Veiculo buscarVeiculoPorPlaca(
            String placa)
            throws VeiculoNaoEncontradoException {

        return consultaVeiculos
                .buscarPorPlaca(placa);
    }

    public Locacao locar(
            String cpf,
            String placa,
            int dias)
            throws RegraNegocioException,
                   VeiculoNaoEncontradoException,
                   DiasInvalidosException,
                   VeiculoIndisponivelException {

        Cliente cliente =
                buscarClientePorCpf(cpf);

        return locacaoService.registrarLocacao(
                cliente,
                placa,
                dias
        );
    }

    public Locacao devolver(
            String placa)
            throws RegraNegocioException {

        return devolucaoService
                .devolver(placa);
    }

    public List<Locacao> listarLocacoes() {

        return new ArrayList<>(
                locacaoService.getLocacoes()
        );
    }
}