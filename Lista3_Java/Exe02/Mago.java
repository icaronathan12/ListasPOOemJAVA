package Lista3_Java.Exe02;

public class Mago {
    protected String nome;
    protected int mana;

    public Mago(String nome) {
        this.nome = nome;
        this.mana = 100;
    }

    //Versão sobrecarregada: sem argumentos (faísca simples):
    public void lancarFeitico() {
        int custo = 5;
        if (this.mana < custo) {
            System.out.println("Mana insuficiente");
            return;
        }
        this.mana -= custo;
        System.out.printf("%s lançou uma faísca simples! Mana restante: %d\n", nome, mana);
    }

    //Versão sobrecarregada: com alvo (raio no alvo):
    public void lancarFeitico(String alvo) {
        int custo = 15;
        if (this.mana < custo) {
            System.out.println("Mana insuficiente");
            return;
        }
        this.mana -= custo;
        System.out.printf("%s lançou um raio em %s! Mana restante: %d\n", nome, alvo, mana);
    }

    //Versão sobrecarregada: com alvo e intensidade (1 a 3, custo 15 vezes a intensidade):
    public void lancarFeitico(String alvo, int intensidade) {
        if (intensidade < 1 || intensidade > 3) {
            System.out.println("Intensidade inválida! Deve ser de 1 a 3.");
            return;
        }

        int custo = 15 * intensidade;
        if (this.mana < custo) {
            System.out.println("Mana insuficiente");
            return;
        }
        this.mana -= custo;
        System.out.printf("%s lançou um feitiço em %s com intensidade %d! Mana restante: %d\n", nome, alvo, intensidade, mana);
    }
}
