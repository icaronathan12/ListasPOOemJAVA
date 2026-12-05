package Lista2_Java.Exe07;

public class Main {
    public static void main(String[] args) {

        // Criando 4 veículos:
        Veiculo v1 = new Veiculo("Fusca");
        System.out.println();
        Carro c1 = new Carro("Civic", "Prata");
        System.out.println();
        CarroDeCorrida f1 = new CarroDeCorrida("Ferrari", "Vermelho", 1, true);
        System.out.println();
        CarroDeCorrida f2 = new CarroDeCorrida("McLaren", "Laranja", 44, true);


        Veiculo[] pista = {v1, c1, f1, f2};

        System.out.println("\n=== INICIANDO AS 5 RODADAS DE ACELERAÇÃO ===");
        for (int i = 1; i <= 5; i++) {
            System.out.printf("--- Rodada %s ---\n", i);
            for (Veiculo veiculoAtual : pista) {
                veiculoAtual.acelerar();
                System.out.printf("%s acelerou. Velocidade atual: %d km/h\n", veiculoAtual.modelo, veiculoAtual.velocidade);
            }
        }

        //Encontrando o vencedor (maior velocidade)
        Veiculo vencedor = pista[0];
        for (int i = 1; i < pista.length; i++) {
            if (pista[i].velocidade > vencedor.velocidade) {
                vencedor = pista[i];
            }
        }

        System.out.println("\n=== RESULTADO FINAL ===");
        System.out.println("Vencedor da corrida: " + vencedor.modelo + " com " + vencedor.velocidade + " km/h!");
        System.out.println("Total de veículos na pista: " + Veiculo.getVeiculosNaPista());
    }
}

/*RESPOSTA:
Os construtores foram criados na ordem de Veículo, Carro e depois CarroDeCorrida.
Isso ocorreu pelo fato de que, em Java,
o construtor da subclasse precisa inicializar o construtor da
classe mãe primeiro (via super).
Sendo assim, o fluxo de criação e execução vai descendo
na hierarquia, garantindo que os atributos que foram herdados
existam antes de construir algo mais específico.
 */