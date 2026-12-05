package Lista3_Java.Exe09;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TESTANDO COMBINAÇÃO 1: Foco em Físico e Canhão ===");
        Torre[] defesa1 = {
                new TorreArqueira("Arqueira Alpha", 100),
                new TorreCanhao("Canhão Bravo", 150),
                new TorreGelo("Gelo Charlie", 120)
        };

        Inimigo[] horda1 = {
                new Goblin("Goblin 1", 30, 10),
                new Goblin("Goblin 2", 30, 10),
                new Ogro("Ogro Chefe", 80, 30),
                new Morcego("Morcego Voador 1", 20, 15),
                new Morcego("Morcego Voador 2", 20, 15),
                new Goblin("Goblin 3", 30, 10),
                new Ogro("Ogro Tanque", 100, 40),
                new Morcego("Morcego Chefe", 40, 25)
        };

        // Rodando a Fase com a Combinação 1
        int moedas1 = 0;
        int escaparam1 = 0;

        for (int turno = 1; turno <= 3; turno++) {
            for (Torre torre : defesa1) {
                for (Inimigo ini : horda1) {
                    if (ini.estaVivo()) {
                        torre.atacar(ini);
                        if (!ini.estaVivo()) {
                            moedas1 += ini.recompensa;
                        }
                        break;
                    }
                }
            }
        }

        for (Inimigo ini : horda1) {
            if (ini.estaVivo()) escaparam1++;
        }

        System.out.printf("\n[Resultado Combinação 1] Escaparam: %d | Moedas: %d\n", escaparam1, moedas1);

        System.out.println("\n=== QUAL DEFESA FUNCIONOU MELHOR? ===");
        System.out.println("A combinação com torres versáteis (Arqueira e Gelo) funciona melhor contra hordas mistas " +
                "porque o Canhão falha totalmente contra os Morcegos (inimigos voadores), enquanto o Gelo " +
                "causa dano dobrado neles e a Arqueira garante cobertura universal sem usar instanceof.");
    }
}
