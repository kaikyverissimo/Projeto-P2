package locadorakaiky.excecoes;

public class DiasInvalidosException extends Exception {

    public DiasInvalidosException(int dias) {
        super(
                "Quantidade de dias inválida: "
                + dias
                + ". Informe um valor maior que zero."
        );
    }
}