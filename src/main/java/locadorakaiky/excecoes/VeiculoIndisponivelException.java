package locadorakaiky.excecoes;

/** RF04 — tentativa de locar um veículo que já está locado. */
public class VeiculoIndisponivelException extends Exception {

    public VeiculoIndisponivelException(String placa) {
        super("O veículo de placa " + placa + " não está disponível para locação.");
    }
}
