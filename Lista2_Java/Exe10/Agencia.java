package Lista2_Java.Exe10;

import java.util.Random;

public class Agencia {
    private Agente[] agentes;

    public Agencia(Agente[] agentes) {
        this.agentes = agentes;
    }

    public Agente escolherAgente(Missao m) {
        Agente melhorAgente = agentes[0];
        double maiorChance = melhorAgente.chanceDeSucesso(m);

        for (int i = 1; i < agentes.length; i++) {
            double chanceAtual = agentes[i].chanceDeSucesso(m);
            if (chanceAtual > maiorChance) {
                maiorChance = chanceAtual;
                melhorAgente = agentes[i];
            }
        }
        return melhorAgente;
    }

    public void executar(Missao m) {
        Agente escolhido = escolherAgente(m);
        double chance = escolhido.chanceDeSucesso(m);
        if (chance < 0.05) chance = 0.05; //Garantia de margem mínima

        Random rand = new Random();
        double sorteio = rand.nextDouble(); //entre 0.0 e 1.0

        boolean sucesso = sorteio <= chance;

        if (sucesso) {
            escolhido.concluirMissao();
        }

        int percentualChance = (int) (chance * 100);
        String resultadoStr = sucesso ? "SUCESSO" : "FALHA";

        System.out.printf("Missão %s (%s, dif. %d): agente %s, chance %d%% – %s\n",
                m.getNome(), m.getTipo(), m.getDificuldade(),
                escolhido.getCodinome(), percentualChance, resultadoStr);
    }

    public Agente[] getAgentes() {
        return agentes;
    }
}