package Lista1_Java.Exe15;

public class Arena {

    //Simula a troca de turnos entre dois lutadores até que um caia
    public static Lutador duelo(Lutador a, Lutador b) {
        System.out.printf("\n*** DUELO INICIADO: %s vs %s ***\n", a.getNome(), b.getNome());
        int turno = 1;

        a.restaurar();
        b.restaurar();

        while (a.estaVivo() && b.estaVivo()) {
            System.out.printf("Turno %d:\n", turno);

            //Se o lutador tiver só o pó (menos de 30% de vida) e tiver poção, ele usa em vez de bater
            if (a.getVida() < (a.getVidaMaxima() * 0.3) && a.getPocoes() > 0) {
                a.tomarPocao();
                System.out.printf(" -> %s usou uma poção! Vida atual: %d/%d\n", a.getNome(), a.getVida(), a.getVidaMaxima());
            } else {
                a.atacar(b);
            }

            if (!b.estaVivo()) break;

            if (b.getVida() < (b.getVidaMaxima() * 0.3) && b.getPocoes() > 0) {
                b.tomarPocao();
                System.out.printf(" -> %s usou uma poção! Vida atual: %d/%d\n", b.getNome(), b.getVida(), b.getVidaMaxima());
            } else {
                b.atacar(a);
            }

            turno++;
        }

        Lutador vencedor = a.estaVivo() ? a : b;
        System.out.printf(">>> VENCEDOR DO DUELO: %s <<<\n", vencedor.getNome());
        return vencedor;
    }

    //Organiza as semifinais e a final do torneio
    public static Lutador torneio(Lutador[] participantes) {
        System.out.println("\n========================================");
        System.out.println("          INÍCIO DO TORNEIO             ");
        System.out.println("========================================");

        //Primeira semifinal
        Lutador v1 = duelo(participantes[0], participantes[1]);
        v1.restaurar();

        //Segunda semifinal
        Lutador v2 = duelo(participantes[2], participantes[3]);
        v2.restaurar();

        System.out.println("\n----------------------------------------");
        System.out.println("             GRANDE FINAL               ");
        System.out.println("----------------------------------------");

        //Duelo final valendo o cinturão
        Lutador campeao = duelo(v1, v2);
        return campeao;
    }
}
