package Lista1_Java.Exe02;

public class Heroi {
    private String nome;
    private String classe;
    private int nivel;
    private int vida;


    public Heroi (String nome, String classe, int nivel, int vida){
        this.nome = nome;
        this.classe = classe;
        this.nivel = nivel;
        this.vida = vida;
    }

    public void apresentarHeroi(){
        System.out.printf("Nome: %s | Classe: %s | Nível: %d | Vida: %d",
                nome, classe, nivel, vida);
    }

    public void receberDano(int dano){
        vida-= dano;
    }
}