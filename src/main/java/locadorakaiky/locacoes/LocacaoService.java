package locadorakaiky.locacoes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import locadorakaiky.consulta.ConsultaVeiculoService;
import locadorakaiky.excecoes.DiasInvalidosException;
import locadorakaiky.excecoes.VeiculoIndisponivelException;
import locadorakaiky.excecoes.VeiculoNaoEncontradoException;
import locadorakaiky.usuarios.Cliente;
import locadorakaiky.veiculos.Veiculo;

public class LocacaoService {

    private final ConsultaVeiculoService consultaVeiculos;
    private final List<Locacao> locacoes =
            new ArrayList<>();

    private int proximoId = 1;

    public LocacaoService(
            ConsultaVeiculoService consultaVeiculos) {

        if (consultaVeiculos == null) {
            throw new IllegalArgumentException(
                    "O serviço de consulta de veículos é obrigatório.");
        }

        this.consultaVeiculos =
                consultaVeiculos;
    }

    public Locacao registrarLocacao(
            Cliente cliente,
            String placa,
            int dias)
            throws VeiculoNaoEncontradoException,
                   DiasInvalidosException,
                   VeiculoIndisponivelException {

        if (cliente == null) {
            throw new IllegalArgumentException(
                    "O cliente é obrigatório para registrar a locação.");
        }

        if (dias <= 0) {
            throw new DiasInvalidosException(dias);
        }

        Veiculo veiculo =
                consultaVeiculos.buscarPorPlaca(placa);

        if (!veiculo.isDisponivel()) {
            throw new VeiculoIndisponivelException(
                    veiculo.getPlaca());
        }

        Locacao locacao =
                new Locacao(
                        proximoId++,
                        cliente,
                        veiculo,
                        dias
                );

        veiculo.setDisponivel(false);

        locacoes.add(locacao);

        return locacao;
    }

    public List<Locacao> getLocacoes() {
        return Collections.unmodifiableList(
                locacoes
        );
    }
}