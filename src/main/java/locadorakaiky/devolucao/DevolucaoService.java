package locadorakaiky.devolucao;

import java.util.List;

import locadorakaiky.excecoes.RegraNegocioException;
import locadorakaiky.locacoes.Locacao;
import locadorakaiky.veiculos.Veiculo;

public class DevolucaoService {

    private final List<Locacao> locacoes;

    public DevolucaoService(
            List<Locacao> locacoes) {

        if (locacoes == null) {
            throw new IllegalArgumentException(
                    "A lista de locações não pode ser nula.");
        }

        this.locacoes = locacoes;
    }

    public Locacao devolver(String placa)
            throws RegraNegocioException {

        if (placa == null
                || placa.trim().isEmpty()) {

            throw new RegraNegocioException(
                    "Informe a placa do veículo a ser devolvido.");
        }

        Locacao locacao =
                buscarLocacaoAtivaPorPlaca(
                        placa.trim()
                );

        if (locacao == null) {
            throw new RegraNegocioException(
                    "Devolução recusada: não existe locação ativa para a placa "
                    + placa.trim()
                    + "."
            );
        }

        locacao.encerrar();

        Veiculo veiculo =
                locacao.getVeiculo();

        veiculo.setDisponivel(true);

        return locacao;
    }

    private Locacao buscarLocacaoAtivaPorPlaca(
            String placa) {

        for (Locacao l : locacoes) {

            if (l.isAtiva()
                    && l.getVeiculo()
                         .getPlaca()
                         .equalsIgnoreCase(placa)) {

                return l;
            }
        }

        return null;
    }
}