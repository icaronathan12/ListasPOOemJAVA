package Lista1_Java.Exe01;

public class Main {
    public static void main(String[] args) {
        Heroi heroi1 = new Heroi("Kael", "Mago", 7, 80);
        Heroi heroi2 = new Heroi("Ícaro", "Guerreiro", 20, 8000);

        heroi1.apresentarHeroi();
        System.out.println();
        heroi2.apresentarHeroi();
    }
}

/*RESPOSTA:
Os heróis são os OBJETOS, que foram criados a partir
do construtor na classe Heroi, onde cada um
possui seus próprios valores independentes
(nome, classe, nível e vida)
 */