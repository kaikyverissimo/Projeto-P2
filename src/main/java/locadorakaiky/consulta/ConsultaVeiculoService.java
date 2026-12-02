package locadorakaiky.consulta;

import java.util.ArrayList;
import java.util.List;

import locadorakaiky.excecoes.VeiculoNaoEncontradoException;
import locadorakaiky.veiculos.Veiculo;

public class ConsultaVeiculoService {

    private final List<Veiculo> veiculos;

    public ConsultaVeiculoService(List<Veiculo> veiculos) {
        if (veiculos == null) {
            throw new IllegalArgumentException("A lista de veículos não pode ser nula.");
        }

        this.veiculos = veiculos;
    }

    public List<Veiculo> listarTodos() {
        return new ArrayList<>(veiculos);
    }

    public List<Veiculo> listarDisponiveis() {
        return listarPorDisponibilidade(true);
    }

    public List<Veiculo> listarIndisponiveis() {
        return listarPorDisponibilidade(false);
    }

    public List<Veiculo> listarPorDisponibilidade(boolean disponivel) {
        List<Veiculo> resultado = new ArrayList<>();

        for (Veiculo v : veiculos) {
            if (v.isDisponivel() == disponivel) {
                resultado.add(v);
            }
        }

        return resultado;
    }

    public Veiculo buscarPorPlaca(String placa)
            throws VeiculoNaoEncontradoException {

        String procurada = normalizar(placa);

        for (Veiculo v : veiculos) {
            if (normalizar(v.getPlaca()).equals(procurada)) {
                return v;
            }
        }

        throw new VeiculoNaoEncontradoException(placa);
    }

    public boolean estaDisponivel(String placa)
            throws VeiculoNaoEncontradoException {

        return buscarPorPlaca(placa).isDisponivel();
    }

    private String normalizar(String placa) {
        return placa == null
                ? ""
                : placa.trim()
                       .replace("-", "")
                       .replace(" ", "")
                       .toUpperCase();
    }
}