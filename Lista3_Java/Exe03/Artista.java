package Lista3_Java.Exe03;

public class Artista extends Colaborador {
    private int assetsEntregues;

    public Artista(String nome, double salarioBase, int assetsEntregues) {
        super(nome, salarioBase);
        this.assetsEntregues = assetsEntregues;
    }

    @Override
    public double calcularPagamento() {
        //Salário base + 80 conto por asset entregue:
        return salarioBase + (assetsEntregues * 80.0);
    }

    @Override
    public String toString() {
        return String.format("Artista: %s | Salario Base: R$ %.2f | Assets Entregues: %d | Pagamento Total: R$ %.2f",
                nome, salarioBase, assetsEntregues, calcularPagamento());
    }
}