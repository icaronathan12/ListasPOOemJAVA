package Lista2_Java.Exe06;

public class Main {
    public static void main(String[] args) {
        TRex trex = new TRex("REX ONA", 9.5, 80);
        Velociraptor velociraptor = new Velociraptor("BLUE", 0.5, 60, 3);
        Triceratops triceratops = new Triceratops("Trixx", 6.0, 50);

        Dinossauro[] parque = {trex, velociraptor, triceratops};

        for (Dinossauro dinoAtual : parque){
            dinoAtual.comer("carne");
            System.out.println();
            dinoAtual.comer("plantas");
            System.out.println();
        }

        System.out.println("\n===== ESTADO FINAL DOS DINO =====");
        for(Dinossauro dinoAtual : parque){
            System.out.printf("Dino: %s | Fome atual: %d | Rugido: %s\n",
                    dinoAtual.nome, dinoAtual.fome, dinoAtual.rugir());
        }

    }
}

/*REPOSTA:
O Java sabe qual versão do comer() usar pelo fato de que,
ao criar o objeto, é criado o objeto da subclasse do dinossauro
desejada. Por exemplo: criando pela subclasse TRex,
o Java vai entender que os tratamentos, métodos a serem chamados,
serão de referência do TRex.
 */
