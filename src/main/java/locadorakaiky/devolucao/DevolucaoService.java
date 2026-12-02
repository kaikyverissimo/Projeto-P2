package locadorakaiky.devolucao;

import java.util.List;

import locadorakaiky.locacoes.Locacao;
import locadorakaiky.excecoes.RegraNegocioException;
import locadorakaiky.veiculos.Veiculo;

/**
 * RF06 - Devolução.
 * Encerra uma locação ativa e restabelece a disponibilidade do veículo.
 * Rejeita devoluções de veículos sem locação ativa.
 */
public class DevolucaoService {

    private final List<Locacao> locacoes;

    public DevolucaoService(List<Locacao> locacoes) {
        if (locacoes == null) {
            throw new IllegalArgumentException("A lista de locações não pode ser nula.");
        }
        this.locacoes = locacoes;
    }

    /**
     * Devolve o veículo identificado pela placa.
     *
     * @return a locação que foi encerrada
     * @throws RegraNegocioException se a placa for inválida ou não houver locação ativa
     */
    public Locacao devolver(String placa) throws RegraNegocioException {
        if (placa == null || placa.trim().isEmpty()) {
            throw new RegraNegocioException("Informe a placa do veículo a ser devolvido.");
        }

        Locacao locacao = buscarLocacaoAtivaPorPlaca(placa.trim());

        if (locacao == null) {
            throw new RegraNegocioException(
                "Devolução recusada: não existe locação ativa para a placa " + placa.trim() + ".");
        }

        // Primeiro encerra a locação; só depois libera o veículo,
        // assim os objetos nunca ficam em estado inconsistente.
        locacao.encerrar();

        Veiculo veiculo = locacao.getVeiculo();
        veiculo.setDisponivel(true);

        return locacao;
    }

    private Locacao buscarLocacaoAtivaPorPlaca(String placa) {
        for (Locacao l : locacoes) {
            if (l.isAtiva() && l.getVeiculo().getPlaca().equalsIgnoreCase(placa)) {
                return l;
            }
        }
        return null;
    }
}