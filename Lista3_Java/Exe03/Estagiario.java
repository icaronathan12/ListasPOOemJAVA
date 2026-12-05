package Lista3_Java.Exe03;


public class Estagiario extends Colaborador {
    private int horasSemanais; // de 20 a 30

    public Estagiario(String nome, double salarioBase, int horasSemanais) {
        super(nome, salarioBase);
        setHorasSemanais(horasSemanais);
    }

    public void setHorasSemanais(int horasSemanais) {
        if (horasSemanais < 20 || horasSemanais > 30) {
            throw new IllegalArgumentException("As horas semanais do estagiário devem estar entre 20 e 30 horas!");
        }
        this.horasSemanais = horasSemanais;
    }

    @Override
    public double calcularPagamento() {
        //Proporcional às horas, considerando 30 horas como 100% (salário base):
        return salarioBase * (horasSemanais / 30.0);
    }

    @Override
    public String toString() {
        return String.format("Estagiário: %s | Salário Base: R$ %.2f | Horas Semanais: %d | Pagamento Total: R$ %.2f",
                nome, salarioBase, horasSemanais, calcularPagamento());
    }
}
