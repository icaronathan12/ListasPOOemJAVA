package Lista1_Java.Exe02;

public class Main {
    static void main(String[] args) {
        {
            Heroi heroi1 = new Heroi("Kael", "Mago", 7, 80);
            Heroi heroi2 = heroi1;
            Heroi heroi3 = new Heroi("Kael", "Mago", 7, 80);

            heroi2.receberDano(30);

            heroi1.apresentarHeroi();
            System.out.println();
            heroi2.apresentarHeroi();
            System.out.println();
            System.out.println(heroi1 == heroi2);
            System.out.println(heroi1 == heroi3);
        }
    }
}


/*O golpe atingiu os dois pois o objeto do heroi2 se tornou o mesmo objeto do heroi1,
 por isso, o que afetava em um, afetava no outro, já que são a mesma coisa.
  Os resultados das igualdades foram diferentes justamente por isso,
  a primeira deu true pois, de fato, ambos são os mesmos, mesmo após o dano recebido,
   já o segundo é falso pois, após o dano, apenas o heroi1 recebeu o dano,
    enquanto o heroi3 continuou com a vida original, já que ele é um objeto
    diferente dos outros dois.*/
