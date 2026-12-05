package Lista3_Java.Exe10;

public class Usuario {
    private String nome;
    private double saldo;
    private boolean temCNH;

    public Usuario(String nome, double saldo, boolean temCNH) {
        this.nome = nome;
        this.saldo = saldo;
        this.temCNH = temCNH;
    }

    public String getNome() {
        return nome;
    }

    public double getSaldo() {
        return saldo;
    }

    public boolean isTemCNH() {
        return temCNH;
    }

    public void recarregar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor de recarga deve ser positivo!");
        }
        this.saldo += valor;
        System.out.printf("Recarga de R$ %.2f realizada com sucesso para %s. Novo saldo: R$ %.2f\n", valor, nome, saldo);
    }

    public boolean pagar(double valor) {
        if (this.saldo < valor) {
            System.out.printf("Pagamento recusado para %s: Saldo insuficiente (Saldo: R$ %.2f, Necessário: R$ %.2f)\n", nome, saldo, valor);
            return false;
        }
        this.saldo -= valor;
        System.out.printf("Pagamento de R$ %.2f efetuado por %s. Saldo restante: R$ %.2f\n", valor, nome, saldo);
        return true;
    }
}
