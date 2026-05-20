package br.com.fiap.bean;

/**
 * Representa um usuário da plataforma SoulUp EcoLoop.
 * Armazena dados pessoais, senha de acesso e o saldo de pontos acumulados.
 *
 * @author Equipe EcoLoop
 * @version 1.0
 */
public class Usuario {

    // -------------------------------------------------------------------------
    // Atributos
    // -------------------------------------------------------------------------
    private int    id;
    private String nome;
    private String email;
    private String senha;
    private int    pontos;
    private String dataCadastro;

    // -------------------------------------------------------------------------
    // Construtor
    // -------------------------------------------------------------------------
    /**
     * Cria um novo usuário com todos os dados necessários.
     *
     * @param id           identificador único do usuário
     * @param nome         nome completo
     * @param email        endereço de e-mail
     * @param senha        senha de acesso do usuário
     * @param pontos       saldo inicial de pontos
     * @param dataCadastro data de cadastro no formato dd/MM/yyyy
     */
    public Usuario(int id, String nome, String email, String senha, int pontos, String dataCadastro) {
        this.id           = id;
        this.nome         = nome;
        this.email        = email;
        this.senha        = senha;
        this.pontos       = pontos;
        this.dataCadastro = dataCadastro;
    }

    // -------------------------------------------------------------------------
    // Getters e Setters
    // -------------------------------------------------------------------------
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public int getPontos() { return pontos; }
    public void setPontos(int pontos) { this.pontos = pontos; }

    public String getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(String dataCadastro) { this.dataCadastro = dataCadastro; }

    // -------------------------------------------------------------------------
    // Métodos da classe
    // -------------------------------------------------------------------------
    /**
     * Adiciona pontos ao saldo do usuário.
     * Valores negativos ou zero são ignorados.
     *
     * @param quantidade quantidade de pontos a adicionar
     */
    public void adicionarPontos(int quantidade) {
        if (quantidade > 0) {
            this.pontos += quantidade;
        }
    }

    /**
     * Debita pontos do saldo do usuário apenas se houver saldo suficiente.
     *
     * @param quantidade quantidade de pontos a debitar
     * @return true se o débito foi realizado, false se saldo insuficiente
     */
    public boolean debitarPontos(int quantidade) {
        if (quantidade > 0 && this.pontos >= quantidade) {
            this.pontos -= quantidade;
            return true;
        }
        return false;
    }

    /**
     * Verifica se a senha informada corresponde à senha do usuário.
     *
     * @param senhaInformada senha digitada pelo usuário
     * @return true se a senha estiver correta, false caso contrário
     */
    public boolean validarSenha(String senhaInformada) {
        return this.senha.equals(senhaInformada);
    }

    /**
     * Retorna uma representação textual do usuário.
     * A senha não é exibida por segurança.
     *
     * @return String com os dados do usuário
     */
    public String toString() {
        return "Usuario{"
                + "id=" + id
                + ", nome='" + nome + "'"
                + ", email='" + email + "'"
                + ", senha='****'"
                + ", pontos=" + pontos
                + ", dataCadastro='" + dataCadastro + "'"
                + "}";
    }
}