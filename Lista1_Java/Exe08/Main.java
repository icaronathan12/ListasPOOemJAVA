package Lista1_Java.Exe08;

public class Main {
    public static void main(String[] args) {
        CarteiraGamer player1 = new CarteiraGamer("Arom Bado", 200);
        CarteiraGamer player2 = new CarteiraGamer("Pedro", 0);

        player1.ganharMoedas(300);
        player1.comprarSkin("Dragão de Neon", 250);
        System.out.println();

        System.out.println(player1.comprarSkin("Lenda Dourada", 1000));
        System.out.println();

        player1.exibirSaldo();

        player1.presentear(20, player2);
        player1.exibirSaldo();
        player2.exibirSaldo();
    }
}

/*RESPOSTA:
jogadoresOnline deve ser static pois é uma variável da classe, ou seja,
o seu valor é compartilhado e pertence a todos os objetos criados (quantidade
de jogadores na sessão).
Já moedas não pode ser pois é um atributo de instância, ou seja,
cada objeto deve ter o seu próprio, independente e isolado.
 */
