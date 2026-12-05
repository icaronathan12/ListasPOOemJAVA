package Lista1_Java.Exe07;

public class Main {
    public static void main(String[] args) {
        CarteiraGamer player1 = new CarteiraGamer("Arom Bado", 200);

        player1.ganharMoedas(300);
        player1.comprarSkin("Dragão de Neon", 250);
        System.out.println();

        System.out.println(player1.comprarSkin("Lenda Dourada", 1000));
        System.out.println();

        player1.exibirSaldo();

    }
}