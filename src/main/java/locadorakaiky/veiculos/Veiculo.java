package locadorakaiky.veiculos;

import java.time.LocalDate;

import locadorakaiky.excecoes.RegraNegocioException;

public abstract class Veiculo implements Calculavel {

    private double valorDiaria;
    private boolean disponivel;
    private String marca;
    private String modelo;
    private String placa;
    private int ano;

    public Veiculo(
            String marca,
            String modelo,
            String placa,
            int ano,
            double valorDiaria,
            boolean disponivel)
            throws RegraNegocioException {

        validarTexto(marca, "A marca");
        validarTexto(modelo, "O modelo");
        validarPlaca(placa);
        validarAno(ano);
        validarValorDiaria(valorDiaria);

        this.valorDiaria = valorDiaria;
        this.marca = marca.trim();
        this.modelo = modelo.trim();
        this.placa = normalizarPlaca(placa);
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

    public double getValorDiaria() {
        return valorDiaria;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public abstract double calcularValorLocacao(int dias);

    @Override
    public String toString() {

        String situacao =
                disponivel ? "Disponível" : "Indisponível";

        return String.format(
                "%s %s | Placa: %s | Ano: %d | R$ %.2f/dia | %s",
                marca,
                modelo,
                placa,
                ano,
                valorDiaria,
                situacao
        );
    }

    private void validarTexto(
            String texto,
            String campo)
            throws RegraNegocioException {

        if (texto == null || texto.trim().isEmpty()) {
            throw new RegraNegocioException(
                    campo + " do veículo é obrigatório.");
        }
    }

    private void validarPlaca(String placa)
            throws RegraNegocioException {

        boolean valida = false;

        if (placa != null) {

            String p = normalizarPlaca(placa);

            valida =
                    p.length() == 7
                    && Character.isLetter(p.charAt(0))
                    && Character.isLetter(p.charAt(1))
                    && Character.isLetter(p.charAt(2))
                    && Character.isDigit(p.charAt(3))
                    && Character.isLetterOrDigit(p.charAt(4))
                    && Character.isDigit(p.charAt(5))
                    && Character.isDigit(p.charAt(6));
        }

        if (!valida) {
            throw new RegraNegocioException(
                    "Placa inválida.");
        }
    }

    private void validarAno(int ano)
            throws RegraNegocioException {

        int anoLimite =
                LocalDate.now().getYear() + 1;

        if (ano < 1900 || ano > anoLimite) {
            throw new RegraNegocioException(
                    "Ano inválido: " + ano + ".");
        }
    }

    private void validarValorDiaria(double valorDiaria)
            throws RegraNegocioException {

        if (valorDiaria <= 0) {
            throw new RegraNegocioException(
                    "O valor da diária deve ser maior que zero.");
        }
    }

    private String normalizarPlaca(String placa) {

        return placa
                .trim()
                .replace("-", "")
                .replace(" ", "")
                .toUpperCase();
    }
}