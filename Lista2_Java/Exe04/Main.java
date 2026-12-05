package Lista2_Java.Exe04;

public class Main {
    public static void main() {
        Lanche lanche = new Lanche("X-Salada", 20.0);
        Combo combo = new Combo("Combo X-Tudo", 25.0, 'M');
        LancheVegano vegano = new LancheVegano("X-Burger Natural", 20.0);
        LancheMonstro monstro = new LancheMonstro("X-Tudo MONSTRO", 30.0, 4);

        Lanche[] comanda = {lanche, combo, vegano, monstro};

        System.out.println("COMANDA\n");
        double totalValor = 0.0;

        for (Lanche lancheAtual : comanda){
            System.out.println(lancheAtual.descricao());
            totalValor += lancheAtual.calcularPreco();
        }

        System.out.println();
        System.out.printf("VALOR TOTAL: R$ %.2f", totalValor);
    }
}
