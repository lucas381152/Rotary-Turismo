

import javax.swing.JOptionPane;

import rotary.Cadastro;
import rotary.Itinerario;
import rotary.Pagamento;
import rotary.Rota;

public class RotaryTurismo {
    public static void main(String[] args) {
        Cadastro cadastro = new Cadastro();
        Rota rota = new Rota();
        Itinerario itinerario = new Itinerario();
        Pagamento pagamento = new Pagamento();

        boolean rodando = true;

        while (rodando) {
            String[] opcoesMenu = {
                "1. Realizar Cadastro",
                "2. Escolher Destino (Requer Cadastro)",
                "3. Preencher Itinerário (Requer Destino)",
                "4. Forma de Pagamento (Requer Itinerário)",
                "5. Emitir Relatório Final",
                "6. Sair"
            };

            String opcao = (String) JOptionPane.showInputDialog(
                    null,
                    "Seja bem-vindo(a) à Rotary Turismo!\nSelecione uma opção para continuar:",
                    "Menu Principal - Rotary Turismo",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    opcoesMenu,
                    opcoesMenu[0]
            );

            if (opcao == null || opcao.contains("Sair")) {
                JOptionPane.showMessageDialog(null, "Obrigado por utilizar a Rotary Turismo!", "Até logo", JOptionPane.INFORMATION_MESSAGE);
                rodando = false;
                break;
            }

            // Controle de fluxo baseado no menu selecionado
            if (opcao.startsWith("1")) {
                cadastro.realizarCadastro();
            } 
            else if (opcao.startsWith("2")) {
                if (!cadastro.isCadastrado()) {
                    exibirAlertaBloqueio("Realize o cadastro antes de escolher o destino.");
                } else {
                    rota.escolherDestino();
                }
            } 
            else if (opcao.startsWith("3")) {
                if (!cadastro.isCadastrado() || !rota.isDestinoEscolhido()) {
                    exibirAlertaBloqueio("Você precisa ter um cadastro e um destino selecionado antes.");
                } else {
                    itinerario.preencherItinerario(rota.getCidade());
                }
            } 
            else if (opcao.startsWith("4")) {
                if (!itinerario.isItinerarioPreenchido()) {
                    exibirAlertaBloqueio("Preencha o itinerário antes de prosseguir para o pagamento.");
                } else {
                    pagamento.processarPagamento();
                }
            } 
            else if (opcao.startsWith("5")) {
                if (!cadastro.isCadastrado() || !rota.isDestinoEscolhido() || 
                    !itinerario.isItinerarioPreenchido() || !pagamento.isPagamentoRegistrado()) {
                    exibirAlertaBloqueio("Não é possível emitir o relatório. Certifique-se de realizar todos os passos do menu (Passos 1 ao 4).");
                } else {
                    // Compilação do relatório final
                    String relatorioFinal = "============= ROTARY TURISMO =============\n" +
                                            "              RELATÓRIO DE VIAGEM         \n" +
                                            "==========================================\n\n" +
                                            cadastro.getResumo() + "\n" +
                                            rota.getResumo() + "\n" +
                                            itinerario.getResumo() + "\n" +
                                            pagamento.getResumo() + "\n" +
                                            "==========================================\n" +
                                            "     Tenha uma excelente viagem!          ";
                                            
                    JOptionPane.showMessageDialog(null, relatorioFinal, "Relatório Final de Viagem", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        }
    }

    private static void exibirAlertaBloqueio(String mensagem) {
        JOptionPane.showMessageDialog(null, mensagem, "Acesso Bloqueado", JOptionPane.WARNING_MESSAGE);
    }
}