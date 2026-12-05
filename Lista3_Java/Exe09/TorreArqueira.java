package Lista3_Java.Exe09;

public class TorreArqueira extends Torre {
    public TorreArqueira(String nome, int custo) {
        super(nome, custo);
    }

    @Override
    public void atacar(Inimigo alvo) {
        //Causa 15 de dano e acerta inimigos voadores (acerta qualquer um):
        System.out.printf("%s disparou flecha em %s\n", nome, alvo.nome);
        alvo.receberDano(15);
    }
}
