package Lista1_Java.Exe01;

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
}

/*Como "Heroi" é o molde, os heróis que criei são os objetos,
onde todos terão a mesma base, porém, cada um tendo suas características únicas*/

