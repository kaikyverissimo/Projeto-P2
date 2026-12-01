package locadorakaiky.excecoes;

/** RF04 — quantidade de dias da locação menor ou igual a zero. */
public class DiasInvalidosException extends Exception {

    public DiasInvalidosException(int dias) {
        super("Quantidade de dias inválida: " + dias + ". Informe um valor maior que zero.");
    }
}
