package Lista3_Java.Exe06;


import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();

        //Banco de dados simulado de jogadores para sortear nas caixas:
        String[] nomes = {"Neymar", "Vinicius Jr", "Messi", "Cristiano", "Mbappe", "De Bruyne", "Kane", "Lewandowski", "Modric", "Bellingham"};
        String[] selecoes = {"Brasil", "Argentina", "Portugal", "França", "Bélgica", "Inglaterra", "Polônia", "Croácia"};

        Album colecionadorA = new Album();
        Album colecionadorB = new Album();

        System.out.println("=== ABRINDO PACOTINHOS (4 pacotes de 5 figurinhas para cada) ===");

        //Abrindo 4 pacotinhos para cada colecionador (totalizando 20 figurinhas sorteadas por colecionador):
        for (int pacote = 1; pacote <= 4; pacote++) {
            System.out.printf("\n--- Pacote %d ---\n", pacote);

            //Colecionador A abre o pacote:
            System.out.println("Colecionador A abriu:");
            for (int i = 0; i < 5; i++) {
                int num = rand.nextInt(30) + 1; //de 1 a 30
                String jog = nomes[rand.nextInt(nomes.length)];
                String sel = selecoes[rand.nextInt(selecoes.length)];

                //10% de chance de sair brilhante (rand.nextDouble() < 0.10):
                boolean brilhante = rand.nextDouble() < 0.10;

                Figurinha f = brilhante ? new FigurinhaBrilhante(num, jog, sel) : new Figurinha(num, jog, sel);
                System.out.println("  -> " + f);
                colecionadorA.colar(f);
            }

            //Colecionador B abre o pacote:
            System.out.println("Colecionador B abriu:");
            for (int i = 0; i < 5; i++) {
                int num = rand.nextInt(30) + 1;
                String jog = nomes[rand.nextInt(nomes.length)];
                String sel = selecoes[rand.nextInt(selecoes.length)];

                boolean brilhante = rand.nextDouble() < 0.10;

                Figurinha f = brilhante ? new FigurinhaBrilhante(num, jog, sel) : new Figurinha(num, jog, sel);
                System.out.println("  -> " + f);
                colecionadorB.colar(f);
            }
        }

        System.out.println("\n=== ESTADO DOS ÁLBUNS ANTES DA TROCA ===");
        System.out.println("Álbum do Colecionador A:");
        colecionadorA.imprimirAlbum();

        System.out.println("\nÁlbum do Colecionador B:");
        colecionadorB.imprimirAlbum();

        //Realizando trocas:
        colecionadorA.trocar(colecionadorB);

        System.out.println("\n=== ESTADO DOS ÁLBUNS DEPOIS DA TROCA ===");
        System.out.println("Álbum do Colecionador A:");
        colecionadorA.imprimirAlbum();

        System.out.println("\nÁlbum do Colecionador B:");
        colecionadorB.imprimirAlbum();
    }
}

/* RESPOSTA:

O operador '==' compara a referência de memória (endereço de heap) dos objetos. Como 'fig1' e 'fig2'
foram criadas com 'new' em posições diferentes da memória, os endereços são distintos, resultando em 'false',
mesmo que o conteúdo interno delas seja idêntico.
O método 'equals(fig2)' executa o método que sobrescrevemos na classe Figurinha, o qual foi programado
para comparar o conteúdo (especificamente o atributo 'numero'). Como os números são iguais, a regra
retorna 'true'.
*/
