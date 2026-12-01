package locadorakaiky.excecoes;

/** RF03 — nenhum veículo encontrado para a placa informada. */
public class VeiculoNaoEncontradoException extends Exception {

    public VeiculoNaoEncontradoException(String placa) {
        super("Veículo não encontrado para a placa: " + placa + ".");
    }
}
