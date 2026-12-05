package Lista3_Java.Exe03;

public class Programador extends Colaborador {
    private int bugsCorrigidos;

    public Programador(String nome, double salarioBase, int bugsCorrigidos) {
        super(nome, salarioBase);
        this.bugsCorrigidos = bugsCorrigidos;
    }

    @Override
    public double calcularPagamento() {
        //Salário base + 15 conto por bug corrigido no mês:
        return salarioBase + (bugsCorrigidos * 15.0);
    }

    @Override
    public String toString() {
        return String.format("Programador: %s | Salario Base: R$ %.2f | Bugs Corrigidos: %d | Pagamento Total: R$ %.2f",
                nome, salarioBase, bugsCorrigidos, calcularPagamento());
    }
}
