package locadorakaiky.veiculos;

public class Carro extends Veiculo {
    public Carro(String marca, String modelo, String placa, int ano, double valorDiaria ){
        super(marca, modelo, placa, ano, valorDiaria, true);
    }
    @Override 
    public double calcularValorLocacao(int dias) {
    double valor = getValorDiaria()* dias+40;

    if (dias >= 7){
        valor = valor * 0.90;
    }
        return valor;
    }
}
