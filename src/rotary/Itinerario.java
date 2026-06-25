package rotary;

import javax.print.attribute.standard.JobHoldUntil;
import javax.swing.JOptionPane;

public class Itinerario {
    private String dataIda;
    private String dataVolta;
    private String meioTransporte;

    public void preencherItinerario(String destino) {

        this.dataIda = JOptionPane.showInputDialog(null,
                "Digite a data de IDA para " + destino + "(ex: DD/MM/AAAA):",
                "Itinerario - Rotary Turismo", JOptionPane.QUESTION_MESSAGE);

        this.dataVolta = JOptionPane.showInputDialog(null,
                "Digite a data de RETORNO de " + destino + "(ex: DD/MM/AAAA):",
                "Itinerario - Rotary Turismo", JOptionPane.QUESTION_MESSAGE);

        String[] transportes = { "Aviao", "Onibus Leito", "Carro Proprio", "Navio" };
        this.meioTransporte = (String) JOptionPane.showInputDialog(

                null,
                "Selecione o meio de transporte:",
                "Transporte Rotary Turismo",
                JOptionPane.QUESTION_MESSAGE,
                null,
                transportes,
                transportes[0]);
        JOptionPane.showMessageDialog(null, "Itenerario salvo com sucesso!", "Sucesso",
                JOptionPane.INFORMATION_MESSAGE);

    }

    public boolean isItinerarioPreenchido() {
        return dataIda != null && dataVolta != null && meioTransporte != null;

    }

    public String getResumo() {
        return "--- ITINERARIO DA VIAGEN ---\n" +
                "Data de ida: " + dataIda + "\n" +
                "Data de Volta: " + dataVolta + "\n" +
                "Meio de TRansporte: " + meioTransporte + "\n";

    }
}
