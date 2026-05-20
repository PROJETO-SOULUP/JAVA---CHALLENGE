package br.com.fiap.bean;

/**
 * Representa uma missão sustentável disponível na plataforma SoulUp EcoLoop.
 * Missões são concluídas por usuários para acumular pontos.
 *
 * Exemplos:
 * - Tirar selfie no transporte público  (+50 pts)
 * - Registrar uso de bicicleta          (+30 pts)
 * - Participar de desafio colaborativo  (+80 pts)
 *
 * @author Equipe EcoLoop
 * @version 1.0
 */
public class Missao {

    // -------------------------------------------------------------------------
    // Atributos
    // -------------------------------------------------------------------------
    private int     id;
    private String  titulo;
    private String  descricao;
    private int     pontosRecompensa;
    private String  categoria;
    private boolean ativa;

    // -------------------------------------------------------------------------
    // Construtor
    // -------------------------------------------------------------------------
    /**
     * Cria uma nova missão sustentável. Toda missão começa ativa por padrão.
     *
     * @param id               identificador único da missão
     * @param titulo           nome da missão
     * @param descricao        descrição detalhada
     * @param pontosRecompensa pontos concedidos ao concluir
     * @param categoria        categoria (ex.: Transporte, Reciclagem, Energia)
     */
    public Missao(int id, String titulo, String descricao, int pontosRecompensa, String categoria) {
        this.id               = id;
        this.titulo           = titulo;
        this.descricao        = descricao;
        this.pontosRecompensa = pontosRecompensa;
        this.categoria        = categoria;
        this.ativa            = true;
    }

    // -------------------------------------------------------------------------
    // Getters e Setters
    // -------------------------------------------------------------------------
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public int getPontosRecompensa() { return pontosRecompensa; }
    public void setPontosRecompensa(int pontosRecompensa) { this.pontosRecompensa = pontosRecompensa; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public boolean isAtiva() { return ativa; }
    public void setAtiva(boolean ativa) { this.ativa = ativa; }

    // -------------------------------------------------------------------------
    // Métodos da classe
    // -------------------------------------------------------------------------
    /**
     * Conclui a missão para o usuário informado, creditando os pontos de recompensa.
     * A missão precisa estar ativa para ser concluída.
     *
     * @param usuario usuário que concluiu a missão
     * @return mensagem com o resultado da operação
     */
    public String concluirMissao(Usuario usuario) {
        if (!ativa) {
            return "Missão '" + titulo + "' está inativa e não pode ser concluída.";
        }
        usuario.adicionarPontos(pontosRecompensa);
        return "Parabéns, " + usuario.getNome() + "! Missão '" + titulo
                + "' concluída. +" + pontosRecompensa + " pontos."
                + "\nSaldo atual: " + usuario.getPontos() + " pts.";
    }

    /**
     * Retorna uma linha descritiva resumida da missão.
     *
     * @return String no formato [Categoria] Titulo | Recompensa: X pts
     */
    public String resumo() {
        return "[" + categoria + "] " + titulo + " | Recompensa: " + pontosRecompensa + " pts";
    }

    /**
     * Retorna uma representação textual da missão.
     *
     * @return String com os dados da missão
     */
    public String toString() {
        return "Missao{"
                + "id=" + id
                + ", titulo='" + titulo + "'"
                + ", categoria='" + categoria + "'"
                + ", pontosRecompensa=" + pontosRecompensa
                + ", ativa=" + ativa
                + "}";
    }
}