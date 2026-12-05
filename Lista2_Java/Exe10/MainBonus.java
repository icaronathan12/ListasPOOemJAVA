package Lista2_Java.Exe10;

import java.util.Scanner;

public class MainBonus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Criação de arrays dinâmicos simples para simular o cadastro interativo:
        Agente[] agentes = new Agente[10];
        int totalAgentes = 0;

        //Pré-cadastro de alguns agentes para facilitar os testes:
        agentes[0] = new Hacker("Pixel", 4, "Python");
        agentes[1] = new MestreDoDisfarce("Sombra", 3, 2);
        agentes[2] = new Piloto("Turbo", 4, "Interceptor V8");
        totalAgentes = 3;

        Agencia agencia = new Agencia(agentes);

        boolean sair = false;
        while (!sair) {
            System.out.println("\n========================================");
            System.out.println("       AGENCIA SECRETA - MENU BONUS     ");
            System.out.println("========================================");
            System.out.println("1. Cadastrar Novo Agente");
            System.out.println("2. Listar Agentes Cadastrados");
            System.out.println("3. Executar Missao Personalizada");
            System.out.println("4. Ver Ranking de Conclusoes");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opcao: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    if (totalAgentes >= agentes.length) {
                        System.out.println("Limite de agentes atingido!");
                        break;
                    }

                    System.out.println("\n--- CADASTRAR AGENTE ---");
                    System.out.print("Digite o codinome (3 a 12 letras, sem espacos): ");
                    String codinome = scanner.nextLine();

                    System.out.print("Digite o nivel de acesso (1 a 5): ");
                    int nivel = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Escolha o tipo de agente:");
                    System.out.println("1. Hacker");
                    System.out.println("2. Mestre do Disfarce");
                    System.out.println("3. Piloto");
                    System.out.print("Opcao de tipo: ");
                    int tipoAgente = scanner.nextInt();
                    scanner.nextLine();

                    try {
                        Agente novoAgente = null;
                        if (tipoAgente == 1) {
                            System.out.print("Informe a linguagem favorita: ");
                            String lang = scanner.nextLine();
                            novoAgente = new Hacker(codinome, nivel, lang);
                        } else if (tipoAgente == 2) {
                            System.out.print("Informe a quantidade de disfarces disponiveis: ");
                            int disf = scanner.nextInt();
                            scanner.nextLine();
                            novoAgente = new MestreDoDisfarce(codinome, nivel, disf);
                        } else if (tipoAgente == 3) {
                            System.out.print("Informe o veiculo do piloto: ");
                            String veiculo = scanner.nextLine();
                            novoAgente = new Piloto(codinome, nivel, veiculo);
                        } else {
                            System.out.println("Tipo invalido! Agente nao cadastrado.");
                            break;
                        }

                        //Redimensiona o array ou adiciona na próxima posição livre:
                        agentes[totalAgentes] = novoAgente;
                        totalAgentes++;
                        System.out.println("Agente cadastrado com sucesso!");

                        //Atualiza a referencia na agencia:
                        agencia = new Agencia(agentes);

                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro ao cadastrar agente: " + e.getMessage());
                    }
                    break;

                case 2:
                    System.out.println("\n--- AGENTES CADASTRADOS ---");
                    if (totalAgentes == 0) {
                        System.out.println("Nenhum agente cadastrado ainda.");
                    } else {
                        for (int i = 0; i < totalAgentes; i++) {
                            Agente a = agentes[i];
                            System.out.printf("[%d] Codinome: %s | Classe: %s | Nivel: %d | Missoes Concluidas: %d\n",
                                    (i + 1), a.getCodinome(), a.getClass().getSimpleName(), a.getNivelAcesso(), a.getMissoesConcluidas());
                        }
                    }
                    break;

                case 3:
                    if (totalAgentes == 0) {
                        System.out.println("Cadastre pelo menos um agente antes de criar missoes!");
                        break;
                    }

                    System.out.println("\n--- CRIAR E EXECUTAR MISSAO ---");
                    System.out.print("Nome da missao: ");
                    String nomeMissao = scanner.nextLine();

                    System.out.print("Tipo da missao (invasao, infiltracao ou fuga): ");
                    String tipoMissao = scanner.nextLine();

                    System.out.print("Dificuldade (1 a 5): ");
                    int dif = scanner.nextInt();
                    scanner.nextLine();

                    try {
                        Missao m = new Missao(nomeMissao, tipoMissao, dif);
                        System.out.println("\n--- RELATORIO DA MISSAO ---");
                        agencia.executar(m);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro ao criar missao: " + e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("\n--- RANKING DE AGENTES ---");
                    if (totalAgentes == 0) {
                        System.out.println("Nenhum agente cadastrado.");
                        break;
                    }

                    //Copia o vetor para ordenar sem perder a ordem original do array principal:
                    Agente[] ranking = new Agente[totalAgentes];
                    for (int i = 0; i < totalAgentes; i++) {
                        ranking[i] = agentes[i];
                    }

                    //Bubble sort por missões concluídas:
                    for (int i = 0; i < ranking.length - 1; i++) {
                        for (int j = 0; j < ranking.length - 1 - i; j++) {
                            if (ranking[j].getMissoesConcluidas() < ranking[j + 1].getMissoesConcluidas()) {
                                Agente temp = ranking[j];
                                ranking[j] = ranking[j + 1];
                                ranking[j + 1] = temp;
                            }
                        }
                    }

                    for (int i = 0; i < ranking.length; i++) {
                        System.out.printf("%d. Codinome: %s (%s) - Missoes Concluidas: %d\n",
                                (i + 1), ranking[i].getCodinome(), ranking[i].getClass().getSimpleName(), ranking[i].getMissoesConcluidas());
                    }
                    break;

                case 5:
                    sair = true;
                    System.out.println("Encerrando o sistema da agencia. Ate mais, meu pcr!");
                    break;

                default:
                    System.out.println("Opcao invalida! Escolha de 1 a 5.");
            }
        }
        scanner.close();
    }
}
