package Lista3_Java.Exe05;

public class Main {
    public static void main(String[] args) {
        Mochila mochila = new Mochila();

        System.out.println("=== PREENCHENDO A MOCHILA ===");
        mochila.guardar(new Arma("Espada Longa", 5.0, 50));
        mochila.guardar(new Pocao("Poção de Vida", 1.5, 40));
        mochila.guardar(new Mapa("Mapa da Ilha", 0.5, "Ilha Perdida"));
        mochila.guardar(new Arma("Adaga Curta", 2.0, 20));
        mochila.guardar(new Pocao("Poção de Mana", 1.0, 30));
        mochila.guardar(new Mapa("Mapa das Cavernas", 0.5, "Montanha Gelada"));

        //Tentando estourar o peso ou limite de 6 itens:
        mochila.guardar(new Arma("Martelo Pesado", 15.0, 90));

        System.out.println("\n=== USANDO TODOS OS ITENS EM UM ÚNICO LAÇO ===");
        Item[] lista = mochila.getItens();
        for (int i = 0; i < mochila.getQuantidade(); i++) {
            System.out.print("- ");
            lista[i].usar();
        }

        System.out.println("\n=== PERCORRENDO COM INSTANCEOF E CASTING ===");
        for (int i = 0; i < mochila.getQuantidade(); i++) {
            Item itemAtual = lista[i];

            if (itemAtual instanceof Arma) {
                Arma armaAtual = (Arma) itemAtual;
                armaAtual.afiar();
            } else if (itemAtual instanceof Mapa) {
                Mapa mapaAtual = (Mapa) itemAtual; // Casting explícito
                mapaAtual.marcarTesouro(15, 30);
            } else if (itemAtual instanceof Pocao) {
                Pocao pocao = (Pocao) itemAtual;
                System.out.printf("Poção %s está vazia? %b\n", pocao.nome, pocao.estaVazia());
            }
        }

        System.out.println("\n=== TESTE DE CAST ERRADO (ClassCastException) ===");
        try {
            Item itemGenerico = new Pocao("Poção Simples", 1.0, 10);
            //Tentando forçar uma Poção a virar Arma (Incompatível em tempo de execução):
            Arma armaErrada = (Arma) itemGenerico;
            armaErrada.afiar();
        } catch (ClassCastException e) {
            System.out.println("Exceção capturada com sucesso: Não é possível converter uma Poção em Arma!");
            System.out.println("Detalhes do erro nativo: " + e.getMessage());
        }
    }
}

/* RESPOSTA:

Porque o compilador do Java faz a checagem com base no tipo estático da variável
(o tipo com que a variável foi declarada),
e não com base no tipo dinâmico do objeto criado na memória.
Como a variável 'i' foi declarado do tipo Item, o compilador
só lê e executa métodos do tipo Item, e como afiar() pertence à subclasse
Arma e não está declarada na classe mãe, o Java gera erro.
*/