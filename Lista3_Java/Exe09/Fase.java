package Lista3_Java.Exe09;

public class Fase {
    private final Torre[] torres;
    private final Inimigo[] inimigos;

    public Fase(Torre[] torres, Inimigo[] inimigos) {
        this.torres = torres;
        this.inimigos = inimigos;
    }

    public void rodarOnda(int turnos) {
        int moedasGanhas = 0;
        int inimigosEscaparam = 0;

        System.out.println("=== INÍCIO DA ONDA DE DEFESA ===");

        for (int t = 1; t <= turnos; t++) {
            System.out.printf("\n--- Turno %d ---\n", t);

            //Cada torre ataca o primeiro inimigo vivo que conseguir acertar:
            for (Torre torre : torres) {
                if (torre == null) continue;

                for (Inimigo inimigo : inimigos) {
                    if (inimigo != null && inimigo.estaVivo()) {
                        torre.atacar(inimigo);

                        //Se o inimigo morreu com o ataque, recolhe a recompensa:
                        if (!inimigo.estaVivo()) {
                            moedasGanhas += inimigo.recompensa; // Acessando o atributo direto
                            System.out.printf("-> Inimigo %s foi derrotado!\n", inimigo.nome);
                        }
                        break; //Torre ataca apenas um inimigo por turno:
                    }
                }
            }
        }

        //Conta quantos inimigos ficaram vivos (escaparam) ao final dos turnos:
        for (Inimigo inimigo : inimigos) {
            if (inimigo != null && inimigo.estaVivo()) {
                inimigosEscaparam++;
            }
        }

        System.out.println("\n=== RELATÓRIO FINAL DA FASE ===");
        System.out.printf("Inimigos que escaparam: %d\n", inimigosEscaparam);
        System.out.printf("Total de moedas ganhas: %d\n", moedasGanhas);
    }
}
