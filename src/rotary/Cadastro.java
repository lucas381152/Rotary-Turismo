package rotary;

import javax.swing.JOptionPane;



public class Cadastro {

    private String nome;
    private String cpf;
    private String telefone;

    public void realizarCadastro() {

        this.nome = JOptionPane.showInputDialog(null, " Digite seu nome completo: ", "Cadastro Rotary Turismo",
                JOptionPane.QUESTION_MESSAGE);
        this.cpf = JOptionPane.showInputDialog(null, " Digite seu cpf: ", "Cadastro Rotary Turismo",
                JOptionPane.QUESTION_MESSAGE);
        this.telefone = JOptionPane.showInputDialog(null, " Digite seu telefone: ", "Cadastro Rotary Turismo",
                JOptionPane.QUESTION_MESSAGE);

        JOptionPane.showMessageDialog(null, "Cadastro realizado com sucesso", "Suceeso",
                JOptionPane.INFORMATION_MESSAGE);

    }

    public boolean isCadastrado() {
        return nome != null && !nome.trim().isEmpty();
    }

    public String getResumo() {
        return "--- DADOS DO CLIENTE----\n" +
                "Nome: " + nome + "\n" +
                "Cpf: " + cpf + "\n" +
                "Telefone: " + telefone + "\n";
    }
}
