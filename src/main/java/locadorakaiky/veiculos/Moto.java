package locadorakaiky.veiculos;

import locadorakaiky.excecoes.RegraNegocioException;

public class Moto extends Veiculo {

    public Moto(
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

        double valor =
                getValorDiaria() * dias;

        if (dias >= 7) {
            valor = valor * 0.90;
        }

        return valor;
    }

    @Override
    public String toString() {
        return "Moto | " + super.toString();
    }
}