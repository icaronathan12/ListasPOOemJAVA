package Lista1_Java.Exe09;

public class Main {
    public static void main(String[] args) {
        Carta carta1 = new Carta("Fênix Ardente", 10, 7, 8);
        Carta carta2 = new Carta("Pedra Celestial", 15, 5, 10);
        Carta carta3 = new Carta("Chupeta Giratória", 5, 12, 7);

        System.out.println(carta1.descricao());
        System.out.println(carta2.descricao());
        System.out.println(carta3.descricao());

        System.out.println(carta1.venceDuelo(carta2));
        System.out.println(carta2.venceDuelo(carta1));
        System.out.println(carta3.venceDuelo(carta1));
    }
}


/*RESPOSTA:
Se você tentar chamar 'new Carta()' sem argumentos, o compilador do Java acusará um erro
de compilação. Isso acontece porque, no momento em que criamos explicitamente um construtor
com parâmetros na classe, o Java deixa de fornecer o construtor padrão vazio (sem argumentos)
automaticamente. Para permitir a criação sem argumentos, seria necessário declarar
 um construtor vazio na classe.
*/