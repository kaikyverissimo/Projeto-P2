package locadorakaiky.veiculos;

public  abstract class Veiculo {

    private double valorDiaria;
    private boolean disponivel;
    private String marca;
    private String modelo;
    private String placa;
    private int ano;

    public Veiculo(String marca, String modelo, String placa, int ano, double valorDiaria, boolean disponivel) {
        this.valorDiaria=valorDiaria;
        this.marca = marca;
        this.modelo = modelo;
        this.placa = placa;
        this.ano = ano;
        this.disponivel = disponivel;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public int getAno() {
        return ano;
    }
    public double getValorDiaria(){
        return valorDiaria;
    }
    public boolean isDisponivel(){
        return disponivel;
    }
    public void setDisponivel(boolean disponivel){
        this.disponivel=disponivel;
    }
    public abstract double calcularValorLocacao(int dias);

}