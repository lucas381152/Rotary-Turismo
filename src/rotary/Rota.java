package rotary;

import javax.swing.JOptionPane;

public class Rota {
    private String cidade;
    private String estado;
    private String[] locaisParaVisitar;

    public void escolherDestino() {
        String[] destinos = {
                "Rio de Janeiro",
                "Salvador",
                "Gramado",
                "Foz do Iguaçu"
        };

        String escolha = (String) JOptionPane.showInputDialog(
                null,
                "Escolha  seu destino",
                "Destinos - Rotary Turismo",
                JOptionPane.QUESTION_MESSAGE,
                null,
                destinos,
                destinos[0]

        );

        if (escolha != null) {
            this.cidade = escolha;
            configurarRota();

        }
    }

    private void configurarRota() {
        switch (this.cidade) {
            case "Rio de Janeiro":
                this.estado = "RJ";
                this.locaisParaVisitar = new String[] {
                        "Cristo Redentor", "Pão de Açúcar", "Copacabana",
                        "Jardim Botânico", "Lapa", "Maracanã", "Parque Lage"
                };
            case "Salvador":
                this.estado = "BA";
                this.locaisParaVisitar = new String[] {
                        "Pelourinho", "Elevador Lacerda", "Farol da Barra",
                        "Igreja do Bonfim", "Mercado Modelo", "Praia de Itapuã", "Dique do Tororó"
                };
            case "Gramado":
                this.estado = "RS";
                this.locaisParaVisitar = new String[] {
                        "Lago Negro", "Mini Mundo", "Rua Torta",
                        "Snowland", "Catedral de Pedra", "Rua Coberta", "Parque Caracol"
                };

                break;
            case "Foz do Iguaçu":
                this.estado = "PR";
                this.locaisParaVisitar = new String[] {
                        "Cataratas do Iguaçu", "Parque das Aves", "Itaipu Binacional",
                        "Marco das Três Fronteiras", "Templo Budista", "Mesquita Omar", "Blue Park"
                };

                break;

        }
    }

    public boolean isDestinoEscolhido() {
        return cidade != null;
    }

    public String getCidade() {
        return cidade;
    }

    public String getResumo() {

        StringBuilder sb = new StringBuilder();
        sb.append("--- DESTINO ESCOLHIDO ---\n");
        sb.append("cidade:").append(" - ").append(estado).append("\n");
        sb.append("Pontos turisticos inclusos( 7 locais): \n");
        for (String local : locaisParaVisitar) {
            sb.append(" * ").append("\n");
        }
        return sb.toString();
    }
}
