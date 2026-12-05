package Lista3_Java.Exe05;

public class Pocao extends Item {
    protected int cura;
    protected boolean usada;

    public Pocao(String nome, double peso, int cura) {
        super(nome, peso);
        this.cura = cura;
        this.usada = false; //A poção só pode ser usada uma vez
    }

    @Override
    public void usar() {
        if (!usada) {
            usada = true;
            System.out.printf("Poção %s bebida! Cura aplicada: %d\n", nome, cura);
        } else {
            System.out.printf("A poção %s já foi usada e está vazia!\n", nome);
        }
    }

    public boolean estaVazia() {
        return usada;
    }
}