package Lista3_Java.Exe02;

public class MagoDeGelo extends Mago {

    public MagoDeGelo(String nome) {
        super(nome);
    }

    @Override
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
        System.out.printf("%s congelou %s por %d turnos! Mana restante: %d\n", nome, alvo, intensidade, mana);
    }
}
