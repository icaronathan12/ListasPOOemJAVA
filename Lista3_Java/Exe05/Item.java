package Lista3_Java.Exe05;

public class Item {
    protected String nome;
    protected double peso;

    public Item(String nome, double peso) {
        this.nome = nome;
        this.peso = peso;
    }

    public void usar() {
        System.out.println("Usando item genérico: " + nome);
    }
}
