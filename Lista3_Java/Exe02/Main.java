package Lista3_Java.Exe02;

public class Main {
    public static void main(String[] args) {
        //Guardando os magos em variáveis do tipo Mago:
        Mago[] magos = {
                new Mago("Magona"),
                new MagoDeFogo("Foguinho"),
                new MagoDeGelo("Gelinho")
        };

        for (Mago magoAtual : magos) {
            System.out.printf("\n--- Testando o mago: %s (%s) ---\n", magoAtual.nome, magoAtual.getClass().getSimpleName());

            magoAtual.lancarFeitico();
            magoAtual.lancarFeitico("Goblin");
            magoAtual.lancarFeitico("Dragão", 2);

            System.out.printf("Mana final de %s: %d\n", magoAtual.nome, magoAtual.mana);
        }
    }
}

/*
RESPOSTA:
A SOBRECARGA (Overload - ex: os vários métodos lancarFeitico() na mesma classe com diferentes parâmetros)
é decidida em TEMPO DE COMPILAÇÃO (Static Binding). O compilador olha para os parâmetros
passados na chamada (ex: se passou string e int) e decide qual método chamar antes de o programa rodar.

A SOBRESCRITA (Override - ex: MagoDeFogo sobrescrevendo lancarFeitico(String alvo))
é decidida em TEMPO DE EXECUÇÃO (Dynamic Dispatch / Polimorfismo). Como a variável do laço
é do tipo Mago, o compilador não sabe de antemão qual objeto real estará lá. Quando o programa roda
e encontra o objeto MagoDeFogo, ele executa o método específico da subclasse (bola de fogo) em vez do método da classe mãe.
*/
