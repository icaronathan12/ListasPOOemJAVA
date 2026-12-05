package Lista3_Java.Exe05;

public class Mochila {
    private Item[] itens;
    private int quantidade;
    private double pesoTotal;
    private final double limiteDePeso = 20.0;

    public Mochila() {
        this.itens = new Item[6]; //Array de 6 posições
        this.quantidade = 0;
        this.pesoTotal = 0.0;
    }

    public boolean guardar(Item item) {
        if (quantidade >= 6) {
            System.out.println("Mochila cheia! Não foi possível guardar: " + item.nome);
            return false;
        }
        if (pesoTotal + item.peso > limiteDePeso) {
            System.out.printf("Peso limite excedido (20kg)! Recusado: %s (Peso: %.1fkg)\n", item.nome, item.peso);
            return false;
        }

        itens[quantidade] = item;
        pesoTotal += item.peso;
        quantidade++;
        System.out.printf("Guardado com sucesso: %s (Peso: %.1fkg)\n", item.nome, item.peso);
        return true;
    }

    public Item[] getItens() {
        return itens;
    }

    public int getQuantidade() {
        return quantidade;
    }
}
