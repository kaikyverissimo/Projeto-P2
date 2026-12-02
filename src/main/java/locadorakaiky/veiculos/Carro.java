package locadorakaiky.veiculos;

import locadorakaiky.excecoes.RegraNegocioException;

public class Carro extends Veiculo {

    public Carro(
            String marca,
            String modelo,
            String placa,
            int ano,
            double valorDiaria)
            throws RegraNegocioException {

        super(
                marca,
                modelo,
                placa,
                ano,
                valorDiaria,
                true
        );
    }

    @Override
    public double calcularValorLocacao(int dias) {
        return getValorDiaria() * dias + 40;
    }

    @Override
    public String toString() {
        return "Carro | " + super.toString();
    }
}