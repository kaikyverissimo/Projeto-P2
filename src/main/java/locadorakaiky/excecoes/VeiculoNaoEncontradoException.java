package locadorakaiky.excecoes;

public class VeiculoNaoEncontradoException extends Exception {

    public VeiculoNaoEncontradoException(String placa) {
        super(
                "Veículo não encontrado para a placa: "
                + placa
                + "."
        );
    }
}