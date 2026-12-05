package Lista3_Java.Exe07;

public class CriaturaPlanta extends Criatura {

    public CriaturaPlanta(String nome, int vida, int ataque) {
        super(nome, vida, ataque);
    }

    @Override
    public String grito() {
        return "Fúria da natureza!";
    }

    @Override
    public int multiplicador(Criatura alvo) {
        if (alvo instanceof CriaturaAgua) {
            return 200; //Dano 200 contra água
        } else if (alvo instanceof CriaturaFogo) {
            return 50;  //Dano 50 contra fogo
        }
        return 100;
    }
}
