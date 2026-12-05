package Lista3_Java.Exe10;

import java.util.Scanner;

public class MenuMobilidade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Montando a frota e a central:
        VeiculoCompartilhado[] frota = {
                new Patinete(90),
                new Patinete(85),
                new BicicletaEletrica(100),
                new BicicletaEletrica(60),
                new CarroEletrico(90),
                new CarroEletrico(50)
        };
        Central central = new Central(frota);

        //Cadastrando um usuário de teste (com CNH e saldo inicial):
        Usuario usuario = new Usuario("Ícaro", 200.0, true);

        int opcao = 0;
        do {
            System.out.println("\n=== APLICATIVO DE MOBILIDADE URBANA ===");
            System.out.println("Usuário logado: " + usuario.getNome() + " | Saldo: R$ " + String.format("%.2f", usuario.getSaldo()));
            System.out.println("1. Ver Relatório da Frota");
            System.out.println("2. Alugar Veículo");
            System.out.println("3. Recarregar Saldo");
            System.out.println("4. Ver Veículo mais barato para uma viagem");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Opção inválida! Digite um número.");
                scanner.nextLine();
                continue;
            }

            switch (opcao) {
                case 1:
                    central.relatorioFrota();
                    break;

                case 2:
                    central.relatorioFrota();
                    System.out.print("\nDigite o código do veículo (ex: V001): ");
                    String codigo = scanner.nextLine().trim();

                    System.out.print("Informe a quantidade de minutos: ");
                    int minutos = scanner.nextInt();
                    scanner.nextLine(); // Limpa o buffer

                    System.out.print("Possui cupom de desconto? (Digite PRIMEIRA, NOITE ou deixe em branco): ");
                    String cupom = scanner.nextLine().trim();

                    boolean sucesso = central.alugar(usuario, codigo, minutos, cupom.isEmpty() ? null : cupom);
                    if (sucesso) {
                        System.out.println("Boa viagem!");
                    }
                    break;

                case 3:
                    System.out.print("Informe o valor da recarga (R$): ");
                    double valor = scanner.nextDouble();
                    scanner.nextLine();
                    try {
                        usuario.recarregar(valor);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 4:
                    System.out.print("Quantos minutos durará a viagem? ");
                    int minBusca = scanner.nextInt();
                    scanner.nextLine();

                    VeiculoCompartilhado barato = central.maisBarato(minBusca);
                    if (barato != null) {
                        double precoEstimado = barato.calcularTarifa(minBusca);
                        System.out.printf("O veículo mais barato disponível é o %s por R$ %.2f para %d minutos.\n",
                                barato.toString(), precoEstimado, minBusca);
                    } else {
                        System.out.println("Nenhum veículo disponível no momento.");
                    }
                    break;

                case 0:
                    System.out.println("Saindo do aplicativo. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
