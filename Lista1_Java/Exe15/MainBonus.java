package Lista1_Java.Exe15;

import java.util.Scanner;

public class MainBonus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Testando a exceção de lutador inválido:
        System.out.println("=== TESTANDO EXCECAO DE LUTADOR INVALIDO ===");
        try {
            Lutador invalido = new Lutador("Apocalipse", 200, 99, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado com sucesso: " + e.getMessage());
        }

        boolean sair = false;
        while (!sair) {
            System.out.println("\n========================================");
            System.out.println("          TORNEIO NA ARENA - MENU       ");
            System.out.println("========================================");
            System.out.println("1. Rodar Torneio Automatico (4 Lutadores padrao)");
            System.out.println("2. Modo Bonus: Montar Lutador e Jogar Torneio Interativo");
            System.out.println("3. Sair");
            System.out.print("Escolha uma opcao: ");

            int opcao = scanner.nextInt();
            scanner.nextLine(); //Limpa o buffer do teclado

            switch (opcao) {
                case 1:
                    Lutador f1 = new Lutador("Ragnar", 120, 15, 8);
                    Lutador f2 = new Lutador("Kira", 100, 12, 12);
                    Lutador f3 = new Lutador("Thorin", 140, 14, 10);
                    Lutador f4 = new Lutador("Guerreiro Neutro");

                    Lutador[] participantesAuto = {f1, f2, f3, f4};

                    Lutador campeaoAuto = Arena.torneio(participantesAuto);

                    System.out.println("\n========================================");
                    System.out.println("       ANUNCIO DO CAMPEAO (AUTOMATICO)  ");
                    System.out.println("========================================");
                    System.out.printf("Campeao: %s\n", campeaoAuto.getNome());
                    System.out.printf("Estatisticas Finais -> ID: %d | Vida: %d/%d | Ataque: %d | Defesa: %d | Pocoes Restantes: %d\n",
                            campeaoAuto.getId(), campeaoAuto.getVida(), campeaoAuto.getVidaMaxima(),
                            campeaoAuto.getAtaque(), campeaoAuto.getDefesa(), campeaoAuto.getPocoes());
                    break;

                case 2:
                    System.out.println("\n--- MONTE SEU PROPRIO LUTADOR ---");
                    System.out.print("Digite o nome do seu Heroi: ");
                    String nomeUser = scanner.nextLine();

                    System.out.print("Digite a Vida Maxima (entre 50 e 150): ");
                    int vidaUser = scanner.nextInt();

                    int ataqueUser = 0;
                    int defesaUser = 0;

                    while (true) {
                        System.out.println("\nDistribua exatamente 30 pontos entre Ataque e Defesa (valores de 1 a 20 cada).");
                        System.out.print("Informe os pontos de Ataque: ");
                        ataqueUser = scanner.nextInt();
                        System.out.print("Informe os pontos de Defesa: ");
                        defesaUser = scanner.nextInt();

                        if ((ataqueUser + defesaUser == 30) && (ataqueUser >= 1 && ataqueUser <= 20) && (defesaUser >= 1 && defesaUser <= 20)) {
                            break;
                        }
                        System.out.println("Soma invalida ou valores fora do intervalo [1, 20]! Tente novamente.");
                    }

                    try {
                        Lutador jogador = new Lutador(nomeUser, vidaUser, ataqueUser, defesaUser);
                        Lutador bot1 = new Lutador("Orion", 110, 14, 10);
                        Lutador bot2 = new Lutador("Zeus", 130, 16, 8);
                        Lutador bot3 = new Lutador("Vortex", 100, 12, 12);

                        jogarTorneioInterativo(scanner, jogador, bot1, bot2, bot3);

                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro ao criar o seu lutador: " + e.getMessage());
                    }
                    break;

                case 3:
                    sair = true;
                    System.out.println("Encerrando o programa. Ate mais, meu pcr!");
                    break;

                default:
                    System.out.println("Opcao invalida! Escolha 1, 2 ou 3.");
            }
        }
        scanner.close();
    }

    private static void jogarTorneioInterativo(Scanner scanner, Lutador jogador, Lutador b1, Lutador b2, Lutador b3) {
        System.out.println("\n========================================");
        System.out.println("      INICIO DO TORNEIO INTERATIVO      ");
        System.out.println("========================================");

        System.out.println("\n--- SEMIFINAL 1 ---");
        Lutador vencedorSemi1 = dueloInterativo(scanner, jogador, b1);

        System.out.println("\n--- SEMIFINAL 2 ---");
        Lutador vencedorSemi2 = Arena.duelo(b2, b3);

        vencedorSemi1.restaurar();
        vencedorSemi2.restaurar();

        System.out.println("\n========================================");
        System.out.println("             GRANDE FINAL               ");
        System.out.println("========================================");

        Lutador campeao;
        if (vencedorSemi1 == jogador || vencedorSemi2 == jogador) {
            Lutador oponente = (vencedorSemi1 == jogador) ? vencedorSemi2 : vencedorSemi1;
            campeao = dueloInterativo(scanner, jogador, oponente);
        } else {
            campeao = Arena.duelo(vencedorSemi1, vencedorSemi2);
        }

        System.out.println("\n========================================");
        System.out.println("        RESULTADO FINAL DO TORNEIO      ");
        System.out.println("========================================");
        System.out.printf("Campeao: %s\n", campeao.getNome());
        if (campeao == jogador) {
            System.out.println("PARABENS! VOCE VENCEU O TORNEIO DA ARENA!");
        } else {
            System.out.println("Voce foi derrotado, mas lutou bravamente ate o fim!");
        }
        System.out.printf("Estatisticas Finais -> Vida: %d/%d | Ataque: %d | Defesa: %d | Pocoes Restantes: %d\n",
                campeao.getVida(), campeao.getVidaMaxima(), campeao.getAtaque(), campeao.getDefesa(), campeao.getPocoes());
    }

    private static Lutador dueloInterativo(Scanner scanner, Lutador jogador, Lutador oponente) {
        System.out.printf("\n*** DUELO: %s vs %s ***\n", jogador.getNome(), oponente.getNome());
        int turno = 1;
        jogador.restaurar();
        oponente.restaurar();

        while (jogador.estaVivo() && oponente.estaVivo()) {
            System.out.printf("\n--- Turno %d ---\n", turno);
            System.out.printf("Seu status (%s) -> Vida: %d/%d | Pocoes: %d\n",
                    jogador.getNome(), jogador.getVida(), jogador.getVidaMaxima(), jogador.getPocoes());
            System.out.printf("Oponente (%s) -> Vida: %d/%d | Pocoes: %d\n",
                    oponente.getNome(), oponente.getVida(), oponente.getVidaMaxima(), oponente.getPocoes());

            System.out.println("Escolha sua acao:");
            System.out.println("1. Atacar");
            System.out.println("2. Tomar Pocao (+30 vida)");
            System.out.print("Sua escolha: ");
            int escolha = scanner.nextInt();

            if (escolha == 1) {
                jogador.atacar(oponente);
            } else if (escolha == 2) {
                if (jogador.tomarPocao()) {
                    System.out.printf(" %s usou uma pocao com sucesso! Vida atual: %d/%d\n",
                            jogador.getNome(), jogador.getVida(), jogador.getVidaMaxima());
                } else {
                    System.out.println(" Falha ao usar pocao (sem pocoes restantes ou vida ja esta no maximo!). Voce perdeu a acao.");
                }
            } else {
                System.out.println(" Opcao invalida! Voce hesitou e perdeu o turno.");
            }

            if (!oponente.estaVivo()) break;

            if (oponente.getVida() < (oponente.getVidaMaxima() * 0.3) && oponente.getPocoes() > 0) {
                oponente.tomarPocao();
                System.out.printf(" [IA] %s usou uma pocao! Vida atual: %d/%d\n", oponente.getNome(), oponente.getVida(), oponente.getVidaMaxima());
            } else {
                oponente.atacar(jogador);
            }

            turno++;
        }

        Lutador vencedor = jogador.estaVivo() ? jogador : oponente;
        System.out.printf(">>> VENCEDOR DO DUELO: %s <<<\n", vencedor.getNome());
        return vencedor;
    }
}
