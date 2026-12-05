package Lista3_Java.Exe01;

public class Main {
    public static void main(String[] args) {
        //Montando o array com um entregador de cada tipo:
        Entregador[] equipe = {
                new Entregador("Pedrão", 15),
                new Ciclista("Ícaro", 22),
                new Motoboy("Adalberto", 45),
                new Drone("Robocop", 30)
        };

        double[] distancias = {3.0, 12.0};

        for (double distanciaAtual : distancias) {
            System.out.printf("\n=== PEDIDO A %.1f KM ===\n", distanciaAtual);

            Entregador melhorEntregador = null;
            double menorTempo = 30000.0;

            for (Entregador entregadorAtual : equipe) {
                double tempo = entregadorAtual.tempoEstimado(distanciaAtual);

                System.out.printf("- %s (%s): ", entregadorAtual.nome, entregadorAtual.meio());
                if (tempo < 0) {
                    System.out.println("Fora do alcance!");
                } else {
                    System.out.printf("%.1f minutos\n", tempo);

                    if (tempo < menorTempo) {
                        menorTempo = tempo;
                        melhorEntregador = entregadorAtual;
                    }
                }
            }

            if (melhorEntregador != null) {
                System.out.printf("===== O melhor entregador para esta entrega é %s (%s) com tempo de %.1f min =====\n",
                        melhorEntregador.nome, melhorEntregador.meio(), menorTempo);
            } else {
                System.out.println("===== Nenhum entregador disponivel para esta distância! =====\n");
            }
        }
    }
}


/*
RESPOSTA:
Mesmo que o for seja do tipo entregador, o Java tem a capacidade de
saber qual tempo executar pelo fato de que ele olha diretamente pro
objeto alocado, podendo assim, diferenciar os métodos de cada subclasse
 */