package Lista3_Java.Exe02;

public class MagoDeFogo extends Mago {

    public MagoDeFogo(String nome) {
        super(nome);
    }

    @Override
    public void lancarFeitico(String alvo) {
        int custo = 20;
        if (this.mana < custo) {
            System.out.println("Mana insuficiente");
            return;
        }
        this.mana -= custo;
        System.out.printf("%s lançou uma bola de fogo em %s! Mana restante: %d\n", nome, alvo, mana);
    }
}
