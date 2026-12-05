package Lista3_Java.Exe10;


public class Main {
    public static void main(String[] args) {
        //Frota com 6 veículos com boas baterias e cadastre 2 usuários:
        VeiculoCompartilhado[] frota = {
                new Patinete(80),      // V001 (Vai ser alugado e ficar indisponível)
                new Patinete(90),      // V002 (Vai ficar disponível)
                new BicicletaEletrica(85), // V003
                new BicicletaEletrica(70), // V004
                new CarroEletrico(90),     // V005 (Tem bateria suficiente para CNH >= 40%)
                new CarroEletrico(60)      // V006
        };

        Central central = new Central(frota);

        Usuario usuarioCNH = new Usuario("Carlos", 150.0, true);
        Usuario usuarioSemCNH = new Usuario("Mariana", 50.0, false);

        System.out.println("=== 2. TESTES DE ALUGUÉIS VÁLIDOS E INVÁLIDOS ===");

        //Aluguel válido com cupom PRIMEIRA:
        System.out.println("\n[Teste A] Aluguel válido com cupom PRIMEIRA:");
        central.alugar(usuarioCNH, "V001", 20, "PRIMEIRA");

        //Aluguel válido sem cupom:
        System.out.println("\n[Teste B] Aluguel válido sem cupom:");
        central.alugar(usuarioCNH, "V003", 30);

        //Tentativa inválida 1: Usuário sem CNH tentando alugar Carro Elétrico (V005):
        System.out.println("\n[Teste C - Inválido] Usuário sem CNH tentando alugar Carro:");
        central.alugar(usuarioSemCNH, "V005", 15);

        //Tentativa inválida 2: Saldo insuficiente:
        System.out.println("\n[Teste D - Inválido] Saldo insuficiente:");
        //Mariana tem 50.0, vamos tentar um aluguel caro de carro com o Carlos (mas fingindo que é saldo baixo):
        Usuario usuarioPobre = new Usuario("João", 5.0, true);
        central.alugar(usuarioPobre, "V005", 60);

        //Tentativa inválida 3: Cupom inexistente:
        System.out.println("\n[Teste E - Inválido] Cupom inexistente:");
        central.alugar(usuarioCNH, "V004", 10, "SUPERDESCONTO");

        //Testando o método maisBarato:
        System.out.println("\n=== TESTE DO VEÍCULO MAIS BARATO PARA 20 MINUTOS ===");
        VeiculoCompartilhado barato = central.maisBarato(20);
        if (barato != null) {
            System.out.printf("Veículo mais barato disponível: %s (Código: %s)\n", barato.toString(), barato.codigo);
        }

        System.out.println("\n=== 3. USANDO INSTANCEOF E CASTING PARA RECARREGAR CARROS ELÉTRICOS ===");
        for (VeiculoCompartilhado veiculoAtual : frota) {
            if (veiculoAtual instanceof CarroEletrico) {
                CarroEletrico carro = (CarroEletrico) veiculoAtual; // Casting explícito
                carro.carregar(); // Chama o método próprio da subclasse
            }
        }

        //Imprimir o relatório final da frota e o saldo de cada usuário:
        central.relatorioFrota();

        System.out.println("\n=== SALDO FINAL DOS USUÁRIOS ===");
        System.out.printf(" - %s: R$ %.2f\n", usuarioCNH.getNome(), usuarioCNH.getSaldo());
        System.out.printf(" - %s: R$ %.2f\n", usuarioSemCNH.getNome(), usuarioSemCNH.getSaldo());
        System.out.printf(" - %s: R$ %.2f\n", usuarioPobre.getNome(), usuarioPobre.getSaldo());
    }
}
