package locadorakaiky.usuarios;

import locadorakaiky.excecoes.RegraNegocioException;

public class Cliente {

    private String nome;
    private int id;
    private String cpf;
    private String telefone;
    private String email;

    public Cliente(
            String nome,
            String cpf,
            String telefone,
            String email,
            int id)
            throws RegraNegocioException {

        validarId(id);
        validarNome(nome);
        validarCpf(cpf);
        validarTelefone(telefone);
        validarEmail(email);

        this.id = id;
        this.nome = nome.trim();
        this.cpf = limparFormatacao(cpf);
        this.telefone = telefone.trim();
        this.email = email.trim().toLowerCase();
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    private void validarId(int id) throws RegraNegocioException {
        if (id <= 0) {
            throw new RegraNegocioException(
                    "O ID do cliente deve ser maior que zero.");
        }
    }

    private void validarNome(String nome) throws RegraNegocioException {
        if (nome == null || nome.trim().length() < 3) {
            throw new RegraNegocioException(
                    "O nome do cliente é obrigatório e deve ter pelo menos 3 caracteres.");
        }
    }

    private void validarCpf(String cpf) throws RegraNegocioException {
        if (cpf == null) {
            throw new RegraNegocioException(
                    "O CPF é obrigatório.");
        }

        String cpfNumerico = limparFormatacao(cpf);

        if (cpfNumerico.length() != 11
                || todosDigitosIguais(cpfNumerico)) {
            throw new RegraNegocioException(
                    "CPF inválido. Deve conter 11 dígitos válidos.");
        }
    }

    private boolean todosDigitosIguais(String numero) {
        for (int i = 1; i < numero.length(); i++) {
            if (numero.charAt(i) != numero.charAt(0)) {
                return false;
            }
        }

        return true;
    }

    private void validarTelefone(String telefone)
            throws RegraNegocioException {

        if (telefone == null
                || limparFormatacao(telefone).length() < 10) {

            throw new RegraNegocioException(
                    "Telefone inválido. Informe DDD + número.");
        }
    }

    private void validarEmail(String email)
            throws RegraNegocioException {

        if (email == null) {
            throw new RegraNegocioException(
                    "E-mail inválido.");
        }

        String e = email.trim();

        int arroba = e.indexOf("@");
        int ultimoPonto = e.lastIndexOf(".");

        if (e.contains(" ")
                || arroba < 1
                || arroba != e.lastIndexOf("@")
                || ultimoPonto < arroba + 2
                || ultimoPonto >= e.length() - 1) {

            throw new RegraNegocioException(
                    "E-mail inválido.");
        }
    }

    private String limparFormatacao(String valor) {

        String resultado = "";

        for (int i = 0; i < valor.length(); i++) {

            char c = valor.charAt(i);

            if (Character.isDigit(c)) {
                resultado = resultado + c;
            }
        }

        return resultado;
    }

    public boolean temCpf(String cpf) {
        return cpf != null
                && this.cpf.equals(limparFormatacao(cpf));
    }
}