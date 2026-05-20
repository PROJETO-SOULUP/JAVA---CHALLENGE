package br.com.fiap.bean;

/**
 * Representa a conversão de pontos SoulUp em crédito de transporte público.
 *
 * Regra de negócio: 100 pontos = R$ 1,00 de crédito de transporte.
 * Ciclo de vida do status: PENDENTE -> APROVADO | CANCELADO
 *
 * @author Equipe EcoLoop
 * @version 1.0
 */
public class ConversaoPontos {

    // -------------------------------------------------------------------------
    // Constante de conversão
    // -------------------------------------------------------------------------
    /** Taxa de conversão: quantidade de pontos equivalente a R$ 1,00 */
    public static final int PONTOS_POR_REAL = 100;

    // -------------------------------------------------------------------------
    // Atributos
    // -------------------------------------------------------------------------
    private int    id;
    private int    usuarioId;
    private int    pontosUtilizados;
    private double valorCredito;
    private String dataConversao;
    private String status;

    // -------------------------------------------------------------------------
    // Construtor
    // -------------------------------------------------------------------------
    /**
     * Cria uma nova solicitação de conversão de pontos.
     * O valor do crédito é calculado automaticamente. O status inicial é PENDENTE.
     *
     * @param id               identificador da conversão
     * @param usuarioId        ID do usuário solicitante
     * @param pontosUtilizados quantidade de pontos a converter
     * @param dataConversao    data da operação no formato dd/MM/yyyy
     */
    public ConversaoPontos(int id, int usuarioId, int pontosUtilizados, String dataConversao) {
        this.id               = id;
        this.usuarioId        = usuarioId;
        this.pontosUtilizados = pontosUtilizados;
        this.valorCredito     = calcularCredito(pontosUtilizados);
        this.dataConversao    = dataConversao;
        this.status           = "PENDENTE";
    }

    // -------------------------------------------------------------------------
    // Getters e Setters
    // -------------------------------------------------------------------------
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    public int getPontosUtilizados() { return pontosUtilizados; }
    public void setPontosUtilizados(int pontosUtilizados) {
        this.pontosUtilizados = pontosUtilizados;
        this.valorCredito     = calcularCredito(pontosUtilizados);
    }

    public double getValorCredito() { return valorCredito; }

    public String getDataConversao() { return dataConversao; }
    public void setDataConversao(String dataConversao) { this.dataConversao = dataConversao; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    // -------------------------------------------------------------------------
    // Métodos da classe
    // -------------------------------------------------------------------------
    /**
     * Calcula o crédito em reais a partir de uma quantidade de pontos.
     *
     * @param pontos quantidade de pontos a converter
     * @return valor equivalente em R$
     */
    public static double calcularCredito(int pontos) {
        return (double) pontos / PONTOS_POR_REAL;
    }

    /**
     * Tenta debitar os pontos do usuário e define o status da conversão.
     * Se o saldo for suficiente, o status muda para APROVADO.
     * Caso contrário, o status muda para CANCELADO.
     *
     * @param usuario usuário que terá os pontos convertidos
     * @return mensagem com o resultado da conversão
     */
    public String aprovar(Usuario usuario) {
        if (!"PENDENTE".equals(this.status)) {
            return "Conversão já processada. Status atual: " + this.status;
        }
        boolean debitado = usuario.debitarPontos(pontosUtilizados);
        if (debitado) {
            this.status = "APROVADO";
            return "Conversão APROVADA!\n"
                    + "  Pontos debitados : " + pontosUtilizados + " pts\n"
                    + "  Crédito gerado   : R$ " + String.format("%.2f", valorCredito) + "\n"
                    + "  Saldo restante   : " + usuario.getPontos() + " pts";
        } else {
            this.status = "CANCELADO";
            return "Conversão CANCELADA: saldo insuficiente.\n"
                    + "  Necessário : " + pontosUtilizados + " pts\n"
                    + "  Disponível : " + usuario.getPontos() + " pts";
        }
    }

    /**
     * Retorna uma representação textual da conversão.
     *
     * @return String com os dados da conversão
     */
    public String toString() {
        return "ConversaoPontos{"
                + "id=" + id
                + ", usuarioId=" + usuarioId
                + ", pontosUtilizados=" + pontosUtilizados
                + ", valorCredito=R$" + String.format("%.2f", valorCredito)
                + ", data='" + dataConversao + "'"
                + ", status='" + status + "'"
                + "}";
    }
}