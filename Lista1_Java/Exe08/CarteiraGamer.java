package Lista1_Java.Exe08;

public class CarteiraGamer {
    private String jogador;
    private int moedas;
    private static int jogadoresOnline = 0;

    public CarteiraGamer(String jogador, int moedas){
        this.jogador = jogador;
        this.moedas = moedas;
        jogadoresOnline++; //A cada objeto criado, é incrementado um jogador online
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

    public static int getJogadoresOnline(){
        return jogadoresOnline;
    }

    public boolean presentear(int qtd, CarteiraGamer amigo){
        if (this.moedas >= qtd){ //Verifica se a quantidade de moedas é maior ou igual a quantidade a ser doada
            this.moedas -= qtd; //Se for maior, é diminuído do saldo do doador
            amigo.ganharMoedas(qtd); //E adicionado ao recebedor
            return true;
        }
        System.out.println("Saldo insuficiente para presentear!");
        return false;
    }

    public void exibirSaldo(){
        System.out.println(moedas);
    }
}
