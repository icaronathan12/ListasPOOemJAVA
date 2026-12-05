package Lista3_Java.Exe03;

public class Colaborador {
    protected String nome;
    protected double salarioBase;

    public Colaborador(String nome, double salarioBase) {
        this.nome = nome;
        setSalarioBase(salarioBase);
    }

    public void setSalarioBase(double salarioBase) {
        if (salarioBase < 1518.0) {
            throw new IllegalArgumentException("O salário base não pode ser abaixo do salário mínimo (R$ 1518.00)!");
        }
        this.salarioBase = salarioBase;
    }

    public double calcularPagamento() {
        return salarioBase;
    }

    @Override
    public String toString() {
        return String.format("Colaborador: %s | Salário Base: R$ %.2f", nome, salarioBase);
    }
}
