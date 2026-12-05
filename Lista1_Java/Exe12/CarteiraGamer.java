package Lista1_Java.Exe12;

public class CarteiraGamer {
    private String jogador;
    private int moedas;
    private static int jogadoresOnline = 0;

    public CarteiraGamer(String jogador, int moedas){
        setJogador(jogador); //O setter é usado pra validar o nome desde a criação
        this.moedas = moedas;
        jogadoresOnline++;
    }

    // Getters
    public String getJogador() {
        return jogador;
    }

    public int getMoedas() {
        return moedas;
    }

    //Setter de jogador que recusa nulo ou vazio:
    public void setJogador(String jogador) {
        if (jogador != null && !jogador.trim().isEmpty()) {
            this.jogador = jogador;
        } else {
            this.jogador = "Desconhecido";
        }
    }

    public void ganharMoedas(int qtd){
        //Anti cheat:
        if (qtd > 500) {
            System.out.println("Atividade suspeita detectada!");
            return;
        }
        if (qtd > 0) {
            moedas += qtd;
        }
    }

    public boolean comprarSkin(String nomeSkin, int preco){
        if (moedas >= preco){
            System.out.printf("Skin %s comprada por %d moedas!\n", nomeSkin, preco);
            moedas -= preco;
            return true;
        }
        System.out.println("Saldo insuficiente!");
        return false;
    }

    public boolean presentear(int qtd, CarteiraGamer amigo){
        if (this.moedas >= qtd){
            this.moedas -= qtd;
            amigo.ganharMoedas(qtd);
            return true;
        }
        System.out.println("Saldo insuficiente para presentear!");
        return false;
    }

    public void exibirSaldo(){
        System.out.println(moedas);
    }
}
