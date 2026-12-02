package locadorakaiky.locacoes;

import java.time.LocalDate;

import locadorakaiky.usuarios.Cliente;
import locadorakaiky.veiculos.Veiculo;

public class Locacao {

    private final int id;
    private final Cliente cliente;
    private final Veiculo veiculo;
    private final int dias;
    private final double valorTotal;
    private final LocalDate dataLocacao;
    private boolean ativa;

    public Locacao(
            int id,
            Cliente cliente,
            Veiculo veiculo,
            int dias) {

        if (cliente == null || veiculo == null) {
            throw new IllegalArgumentException(
                    "Cliente e veículo são obrigatórios.");
        }

        if (dias <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade de dias deve ser maior que zero.");
        }

        this.id = id;
        this.cliente = cliente;
        this.veiculo = veiculo;
        this.dias = dias;
        this.valorTotal =
                veiculo.calcularValorLocacao(dias);
        this.dataLocacao =
                LocalDate.now();
        this.ativa = true;
    }

    public void encerrar() {
        this.ativa = false;
    }

    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public int getDias() {
        return dias;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public LocalDate getDataLocacao() {
        return dataLocacao;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public String getSituacao() {
        return ativa ? "ATIVA" : "ENCERRADA";
    }

    @Override
    public String toString() {

        return String.format(
                "Locação #%d | %s | %s | %d dia(s) | R$ %.2f | %s",
                id,
                cliente.getNome(),
                veiculo.getPlaca(),
                dias,
                valorTotal,
                getSituacao()
        );
    }
}