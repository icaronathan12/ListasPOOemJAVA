package Lista1_Java.Exe07;

public class CarteiraGamer {
    private String jogador;
    private int moedas;

    public CarteiraGamer(String jogador, int moedas){
        this.jogador = jogador;
        this.moedas = moedas;
    }

    public void ganharMoedas(int qtd){
        if (qtd > 0) {
            moedas += qtd;
        }
    }

    public boolean comprarSkin(String nomeSkin, int preco){
        if (moedas >= preco){
            System.out.printf("Skin %s comprada por %d moedas!", nomeSkin, preco);
            moedas -= preco;
            return true;
        }
        System.out.println("Saldo insuficiente!");
        return false;
    }

    public void exibirSaldo(){
        System.out.println(moedas);
    }
}
