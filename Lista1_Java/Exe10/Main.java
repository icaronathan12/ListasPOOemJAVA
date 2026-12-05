package Lista1_Java.Exe10;

public class Main {
    public static void main(String[] args) {
        Pizza pizza1 = new Pizza("4 queijos", 'M', true);
        Pizza pizza2 = new Pizza("Presunto");
        Pizza pizza3 = new Pizza();

        Pizza[] pizzas = {pizza1, pizza2, pizza3};
        double totalPedido = 0;

        for (Pizza pizzaAtual : pizzas){
            System.out.printf("= 1x Pizza de %s (Tam %c) | Borda Recheada: %b --- Valor: R$ %.2f\n",
                    pizzaAtual.getSabor(), pizzaAtual.getTamanho(), pizzaAtual.isBordaRecheada(), pizzaAtual.calcularPreco(),
                    totalPedido += pizzaAtual.calcularPreco());
        }
        System.out.printf("===== TOTAL A PAGAR: R$ %.2f\n", totalPedido);
    }
}
