package rotary;

import javax.swing.JOptionPane;

public class Pagamento {

    private String formaEscolhida;
    private double valorTotal = 2500.00;

    public void processarPagamento() {
        String[] opcoes = { "Dinheiro (10% de desconto)", "Pix (10% de desconto", "Cartao de Credito" };
        String escolha = (String) JOptionPane.showInputDialog(
                null,
                "Valor do Pacote: R$ " + valorTotal + "\nSelecione a forma de Pagamento",
                "Pagamento - Rotary Turismo",
                JOptionPane.QUESTION_MESSAGE,
                null,
                opcoes,
                opcoes[0]);
        if (escolha == null)
            return;
        if (escolha.contains("Dinheiro") || escolha.contains("Pix")) {
            double valorComDesconto = valorTotal * 0.90;
            this.formaEscolhida = escolha.split(" ")[0] + "(valor final com Desconto: R$ " + valorComDesconto + ")";
            JOptionPane.showMessageDialog(null, "Pagamento em " + escolha.split(" ")[0] + "registrado", "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE);

        }else{
            String[] parcelas = new String[12];
            for (int i = 1; i <= 12; i++) {
                double valorParcela = valorTotal / i;
                parcelas[i - 1] = i + "x de R$ " + String.format("%.2f", valorParcela);

            }

            String parcelaEscolhida = (String) JOptionPane.showInputDialog( null,
                "Selecione o parcelamento no cartao de credito:  ",
                "Parcelas Cartao de Credito",
                JOptionPane.QUESTION_MESSAGE,
                null,
                parcelas,
                parcelas[0]

            );
            if (parcelaEscolhida != null) {
                this.formaEscolhida = "Cartao de Credito - " + parcelaEscolhida;
                JOptionPane.showMessageDialog(null," Pagamento parcelado registrado com sucesso", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                
            }
        }
    }

    public boolean isPagamentoRegistrado() {
        return formaEscolhida != null;

    }

    public String getResumo() {
        return "--- DETALHES DO PAGAMENTO ---\n" +
                "Forma de Pagamento: " + formaEscolhida + "\n" +
                "Valor Total de Referencia: R$ " + valorTotal + "\n";
    }
}
