package br.com.fiap.main;

import br.com.fiap.bean.ConversaoPontos;
import br.com.fiap.bean.ImpactoAmbiental;
import br.com.fiap.bean.Missao;
import br.com.fiap.bean.Usuario;
import br.com.fiap.bean.Voucher;

import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Classe principal do sistema SoulUp EcoLoop.
 * Responsável por instanciar todos os objetos e executar o fluxo completo
 * de pontos sustentáveis para crédito de transporte público.
 *
 * Equipe: EcoLoop
 * Integrantes:
 *   Gustavo Neri Andrade         (RM 572722)
 *   Miguel Vieira Martins        (RM 571978)
 *   Carlos Americo M. Brambilla  (RM 571250)
 *   Thiago Vendrami Luca         (RM 572942)
 *   Murilo da Silva Lourenco     (RM 573959)
 *
 * @author Equipe EcoLoop
 * @version 1.0
 */
public class Main {

    public static void main(String[] args) {

        // Formatador de data padrão do sistema
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // ------------------------------------------------------------------ //
        //  BOAS-VINDAS                                                        //
        // ------------------------------------------------------------------ //
        JOptionPane.showMessageDialog(
                null,
                "Bem-vindo ao SoulUp EcoLoop!\n\n"
                        + "Converta seus pontos sustentáveis em\n"
                        + "créditos de transporte público.\n\n"
                        + "Equipe EcoLoop – FIAP 2026",
                "SoulUp EcoLoop",
                JOptionPane.INFORMATION_MESSAGE
        );

        // ================================================================== //
        //  BLOCO 1 – CADASTRO DE USUÁRIOS                                    //
        // ================================================================== //
        String qtdUsuariosStr = JOptionPane.showInputDialog(
                null,
                "Quantos usuários deseja cadastrar?",
                "Cadastro de Usuários",
                JOptionPane.QUESTION_MESSAGE
        );

        int qtdUsuarios = Integer.parseInt(qtdUsuariosStr.trim());
        Usuario[] usuarios = new Usuario[qtdUsuarios];

        for (int i = 0; i < qtdUsuarios; i++) {

            JOptionPane.showMessageDialog(
                    null,
                    "Cadastrando Usuário " + (i + 1) + " de " + qtdUsuarios,
                    "Novo Usuário",
                    JOptionPane.INFORMATION_MESSAGE
            );

            String nome = JOptionPane.showInputDialog(
                    null,
                    "Nome do usuário " + (i + 1) + ":",
                    "Usuário " + (i + 1),
                    JOptionPane.QUESTION_MESSAGE
            );

            String email = JOptionPane.showInputDialog(
                    null,
                    "E-mail do usuário " + (i + 1) + ":",
                    "Usuário " + (i + 1),
                    JOptionPane.QUESTION_MESSAGE
            );

            String senha = JOptionPane.showInputDialog(
                    null,
                    "Crie uma senha para o usuário " + (i + 1) + ":",
                    "Usuário " + (i + 1),
                    JOptionPane.QUESTION_MESSAGE
            );

            String pontosStr = JOptionPane.showInputDialog(
                    null,
                    "Pontos iniciais do usuário:",
                    "Usuário " + (i + 1),
                    JOptionPane.QUESTION_MESSAGE
            );

            int pontos = Integer.parseInt(pontosStr.trim());

            // Data de cadastro preenchida automaticamente com o dia atual
            String dataCadastro = LocalDate.now().format(formato);

            usuarios[i] = new Usuario(i + 1, nome.trim(), email.trim(), senha.trim(), pontos, dataCadastro);

            JOptionPane.showMessageDialog(
                    null,
                    "Usuário cadastrado com sucesso!\n\n" + usuarios[i].toString(),
                    "Usuário " + (i + 1) + " Cadastrado",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }

        // ================================================================== //
        //  BLOCO 2 – CADASTRO DE MISSÕES                                     //
        // ================================================================== //
        String qtdMissoesStr = JOptionPane.showInputDialog(
                null,
                "Quantas missões deseja cadastrar?",
                "Cadastro de Missões",
                JOptionPane.QUESTION_MESSAGE
        );

        int qtdMissoes = Integer.parseInt(qtdMissoesStr.trim());
        Missao[] missoes = new Missao[qtdMissoes];

        String[] categorias = {"Transporte", "Reciclagem", "Energia", "Alimentacao", "Outro"};

        for (int i = 0; i < qtdMissoes; i++) {

            JOptionPane.showMessageDialog(
                    null,
                    "Cadastrando Missão " + (i + 1) + " de " + qtdMissoes,
                    "Nova Missão",
                    JOptionPane.INFORMATION_MESSAGE
            );

            String titulo = JOptionPane.showInputDialog(
                    null,
                    "Título da missão " + (i + 1) + ":\n(ex: Selfie no ônibus, Andar de metrô)",
                    "Missão " + (i + 1),
                    JOptionPane.QUESTION_MESSAGE
            );

            String descricao = JOptionPane.showInputDialog(
                    null,
                    "Descrição da missão " + (i + 1) + ":",
                    "Missão " + (i + 1),
                    JOptionPane.QUESTION_MESSAGE
            );

            String pontosStr = JOptionPane.showInputDialog(
                    null,
                    "Pontos de recompensa (ex: 50):",
                    "Missão " + (i + 1),
                    JOptionPane.QUESTION_MESSAGE
            );

            int pontosRecompensa = Integer.parseInt(pontosStr.trim());

            String categoria = (String) JOptionPane.showInputDialog(
                    null,
                    "Selecione a categoria da missão " + (i + 1) + ":",
                    "Categoria",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    categorias,
                    categorias[0]
            );

            if (categoria == null) categoria = "Outro";

            missoes[i] = new Missao(i + 1, titulo.trim(), descricao.trim(), pontosRecompensa, categoria);

            JOptionPane.showMessageDialog(
                    null,
                    "Missão cadastrada com sucesso!\n\n" + missoes[i].resumo(),
                    "Missão " + (i + 1) + " Cadastrada",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }

        // ================================================================== //
        //  BLOCO 3 – CONCLUSÃO DE MISSÃO                                     //
        // ================================================================== //
        JOptionPane.showMessageDialog(
                null,
                "Agora vamos simular a conclusão de uma missão!\nO usuário receberá os pontos de recompensa.",
                "Conclusão de Missão",
                JOptionPane.INFORMATION_MESSAGE
        );

        StringBuilder listaUsuarios = new StringBuilder("Selecione o número do usuário:\n\n");
        for (int i = 0; i < usuarios.length; i++) {
            listaUsuarios.append((i + 1)).append(". ")
                    .append(usuarios[i].getNome())
                    .append(" — Saldo: ").append(usuarios[i].getPontos()).append(" pts\n");
        }

        String idxUsuarioStr = JOptionPane.showInputDialog(
                null,
                listaUsuarios.toString(),
                "Selecionar Usuário",
                JOptionPane.QUESTION_MESSAGE
        );
        int idxUsuario = Integer.parseInt(idxUsuarioStr.trim()) - 1;

        StringBuilder listaMissoes = new StringBuilder("Selecione o número da missão concluída:\n\n");
        for (int i = 0; i < missoes.length; i++) {
            listaMissoes.append((i + 1)).append(". ").append(missoes[i].resumo()).append("\n");
        }

        String idxMissaoStr = JOptionPane.showInputDialog(
                null,
                listaMissoes.toString(),
                "Selecionar Missão",
                JOptionPane.QUESTION_MESSAGE
        );
        int idxMissao = Integer.parseInt(idxMissaoStr.trim()) - 1;

        String resultadoConclusao = missoes[idxMissao].concluirMissao(usuarios[idxUsuario]);

        JOptionPane.showMessageDialog(
                null,
                resultadoConclusao,
                "Missão Concluída!",
                JOptionPane.INFORMATION_MESSAGE
        );

        // ================================================================== //
        //  BLOCO 4 – CONVERSÃO DE PONTOS                                     //
        // ================================================================== //
        JOptionPane.showMessageDialog(
                null,
                "Vamos converter pontos em crédito de transporte público!\n\n"
                        + "Taxa: " + ConversaoPontos.PONTOS_POR_REAL + " pontos = R$ 1,00",
                "Conversão de Pontos",
                JOptionPane.INFORMATION_MESSAGE
        );

        StringBuilder listaUsuarios2 = new StringBuilder("Selecione o número do usuário para a conversão:\n\n");
        for (int i = 0; i < usuarios.length; i++) {
            listaUsuarios2.append((i + 1)).append(". ")
                    .append(usuarios[i].getNome())
                    .append(" — Saldo: ").append(usuarios[i].getPontos()).append(" pts\n");
        }

        String idxConvStr = JOptionPane.showInputDialog(
                null,
                listaUsuarios2.toString(),
                "Conversão de Pontos",
                JOptionPane.QUESTION_MESSAGE
        );
        int idxConv = Integer.parseInt(idxConvStr.trim()) - 1;
        Usuario usuarioConversao = usuarios[idxConv];

        String pontosConvStr = JOptionPane.showInputDialog(
                null,
                "Quantos pontos " + usuarioConversao.getNome() + " deseja converter?\n"
                        + "Saldo disponível: " + usuarioConversao.getPontos() + " pts\n"
                        + "(mínimo: 100 pontos = R$ 1,00)",
                "Pontos para Conversão",
                JOptionPane.QUESTION_MESSAGE
        );
        int pontosConverter = Integer.parseInt(pontosConvStr.trim());

        // Data da conversão preenchida automaticamente com o dia atual
        String dataConversao = LocalDate.now().format(formato);

        ConversaoPontos conversao = new ConversaoPontos(
                1, usuarioConversao.getId(), pontosConverter, dataConversao
        );

        String resultadoConversao = conversao.aprovar(usuarioConversao);

        int tipoMsgConversao = "APROVADO".equals(conversao.getStatus())
                ? JOptionPane.INFORMATION_MESSAGE
                : JOptionPane.WARNING_MESSAGE;

        JOptionPane.showMessageDialog(
                null,
                resultadoConversao,
                "Resultado da Conversão",
                tipoMsgConversao
        );

        // ================================================================== //
        //  BLOCO 5 – GERAÇÃO E USO DE VOUCHER                               //
        // ================================================================== //
        if ("APROVADO".equals(conversao.getStatus())) {

            String[] operadores = {"SPTrans", "Metro SP", "EMTU", "CPTM", "Outro"};
            String operador = (String) JOptionPane.showInputDialog(
                    null,
                    "Selecione o operador de transporte para o voucher:",
                    "Operador de Transporte",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    operadores,
                    operadores[0]
            );
            if (operador == null) operador = "SPTrans";

            // Data de emissão = hoje; validade = hoje + 1 ano, ambas automáticas
            String dataEmissao  = LocalDate.now().format(formato);
            String dataValidade = LocalDate.now().plusYears(1).format(formato);

            String codigoVoucher = "ECO-" + usuarioConversao.getId()
                    + "-" + (System.currentTimeMillis() % 100000);

            Voucher voucher = new Voucher(
                    1, usuarioConversao.getId(), conversao.getId(),
                    codigoVoucher, conversao.getValorCredito(),
                    dataEmissao, dataValidade, operador
            );

            JOptionPane.showMessageDialog(
                    null,
                    voucher.exibirDetalhes(),
                    "Voucher Gerado!",
                    JOptionPane.INFORMATION_MESSAGE
            );

            int opcaoUsar = JOptionPane.showConfirmDialog(
                    null,
                    "Deseja simular a utilização do voucher agora?",
                    "Utilizar Voucher",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );

            if (opcaoUsar == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(
                        null,
                        voucher.utilizar(),
                        "Voucher Utilizado",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "Voucher não gerado pois a conversão foi cancelada.\nVerifique o saldo de pontos.",
                    "Voucher Não Gerado",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        // ================================================================== //
        //  BLOCO 6 – REGISTRO DE IMPACTO AMBIENTAL                          //
        // ================================================================== //
        JOptionPane.showMessageDialog(
                null,
                "Vamos registrar o impacto ambiental da sua viagem!\n\n"
                        + "Carro particular : " + ImpactoAmbiental.EMISSAO_CARRO_KG_KM + " kg CO2/km\n"
                        + "Ônibus (por pass): " + ImpactoAmbiental.EMISSAO_ONIBUS_KG_KM + " kg CO2/km\n"
                        + "Economia         : " + ImpactoAmbiental.ECONOMIA_CO2_KG_KM + " kg CO2/km",
                "Impacto Ambiental",
                JOptionPane.INFORMATION_MESSAGE
        );

        String kmStr = JOptionPane.showInputDialog(
                null,
                "Quantos km foram percorridos via transporte público?",
                "Quilometragem",
                JOptionPane.QUESTION_MESSAGE
        );
        double km = Double.parseDouble(kmStr.trim().replace(",", "."));

        // Data do impacto preenchida automaticamente com o dia atual
        String dataImpacto = LocalDate.now().format(formato);

        ImpactoAmbiental impacto = new ImpactoAmbiental(
                1, usuarios[idxUsuario].getId(), km, dataImpacto
        );

        JOptionPane.showMessageDialog(
                null,
                impacto.gerarRelatorio(),
                "Relatório de Impacto Ambiental",
                JOptionPane.INFORMATION_MESSAGE
        );

        // ================================================================== //
        //  BLOCO 7 – RESUMO FINAL NO CONSOLE                                //
        // ================================================================== //
        System.out.println("\n==========================================");
        System.out.println("   RESUMO FINAL – SoulUp EcoLoop");
        System.out.println("==========================================");

        System.out.println("\n[ USUÁRIOS CADASTRADOS ]");
        for (Usuario u : usuarios) {
            System.out.println("  " + u.toString());
        }

        System.out.println("\n[ MISSÕES CADASTRADAS ]");
        for (Missao m : missoes) {
            System.out.println("  " + m.toString());
        }

        System.out.println("\n[ CONVERSÃO DE PONTOS ]");
        System.out.println("  " + conversao.toString());

        System.out.println("\n[ IMPACTO AMBIENTAL ]");
        System.out.println("  " + impacto.toString());

        System.out.println("\n[ TABELA DE CONVERSÃO ]");
        int[] exemplosPontos = {100, 250, 500, 1000};
        for (int pts : exemplosPontos) {
            System.out.printf("  %5d pontos => R$ %.2f%n", pts, ConversaoPontos.calcularCredito(pts));
        }

        System.out.println("\n==========================================");
        System.out.println("   Obrigado por usar o SoulUp EcoLoop!");
        System.out.println("==========================================\n");

        JOptionPane.showMessageDialog(
                null,
                "Sistema encerrado com sucesso!\n\nObrigado por usar o SoulUp EcoLoop!\n\nEquipe EcoLoop – FIAP 2026",
                "Até logo!",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}