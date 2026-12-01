package locadorakaiky.usuarios;

import locadorakaiky.excecoes.RegraNegocioException;

public class Cliente {

    private String nome;
    private int id;
    private String cpf;
    private String telefone;
    private String email;

    public Cliente(String nome, String cpf, String telefone, String email, int id) throws RegraNegocioException {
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
    public int getId(){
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

    // --- Métodos Privados de Validação ---

    private void validarId(int id) throws RegraNegocioException {
        if (id <= 0) {
            throw new RegraNegocioException("O ID do cliente deve ser maior que zero.");
        }
    }

    private void validarNome(String nome) throws RegraNegocioException {
        if (nome == null || nome.trim().length() < 3) {
            throw new RegraNegocioException("O nome do cliente é obrigatório e deve ter pelo menos 3 caracteres.");
        }
    }

    private void validarCpf(String cpf) throws RegraNegocioException {
        if (cpf == null) {
            throw new RegraNegocioException("O CPF é obrigatório.");
        }
        String cpfNumerico = limparFormatacao(cpf);
        if (!cpfNumerico.matches("\\d{11}") || cpfNumerico.matches("(\\d)\\1{10}")) {
            throw new RegraNegocioException("CPF inválido. Deve conter 11 dígitos válidos.");
        }
    }

    private void validarTelefone(String telefone) throws RegraNegocioException {
        if (telefone == null || limparFormatacao(telefone).length() < 10) {
            throw new RegraNegocioException("Telefone inválido. Informe DDD + número (mínimo 10 dígitos).");
        }
    }

    private void validarEmail(String email) throws RegraNegocioException {
        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new RegraNegocioException("E-mail inválido.");
        }
    }

    private String limparFormatacao(String valor) {
        return valor.replaceAll("[^0-9]", "");
    }

}
