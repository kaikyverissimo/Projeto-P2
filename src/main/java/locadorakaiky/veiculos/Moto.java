package locadorakaiky.veiculos;

public class Moto extends Veiculo{
    public Moto(String placa, int ano, String modelo, String marca,double valorDiaria ){
        super(marca, modelo, placa, ano, valorDiaria, true);
    }
    
    @Override 
    public double calcularValorLocacao(int dias){
        double valor = getValorDiaria() * dias;

        if (dias >= 7){ 
            valor = valor * 0.90;
        }
        return valor;
    }
}
