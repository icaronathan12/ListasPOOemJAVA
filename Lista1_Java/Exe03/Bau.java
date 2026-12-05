package Lista1_Java.Exe03;

public class Bau {
    private String item;
    private int moedas;
    private double raridade;
    private boolean trancado;

    public Bau(String item, int moedas, double raridade, boolean trancado) {
        this.item = item;
        this.moedas = moedas;
        this.raridade = raridade;
        this.trancado = trancado;
    }

    public String getItem(){
        return item;
    }

    public Bau(){}

    public void acessarBau() {
        System.out.printf("Nome: %s | Moedas: %d | Raridade: %.2f | Trancado: %b",
                item, moedas, raridade, trancado);
    }
}
