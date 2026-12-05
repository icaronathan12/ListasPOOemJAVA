package Lista2_Java.Exe03;

public class Main {
    public static void main(String[] args) {
        Guitarra guitarra = new Guitarra("Pérola Negra", 6);
        Bateria bateria = new Bateria("Batera Esquelética", 7);

        guitarra.setVolume(12);
        guitarra.setVolume(9);

        bateria.setVolume(7);

        //Tentando tocar a guitarra antes de afinar ela:
        guitarra.solo();
        System.out.println();

        //Afinando:
        guitarra.afinar();
        System.out.println();
        bateria.afinar();
        System.out.println();

        //Tocando a guitarra dps de afinada:
        guitarra.solo();
        System.out.println();

        //Testando as virada de bateria até chegar no limite:
        bateria.viradaDeBateria();
        bateria.viradaDeBateria();
    }
}
/*RESPOSTA:
A diferença entre eles é que, no private, ao ser criado na
classe mãe, é necessário também a criação de getters
e setters para que essa variável/atributo receba qualquer
interação nas subclasses.
Já no protected, as subclasses da classe mãe têm acesso
para alteração e interação das coisas herdadas da classe mãe
sem necessidade de meios externos.
 */
