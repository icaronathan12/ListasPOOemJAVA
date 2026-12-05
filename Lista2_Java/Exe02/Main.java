package Lista2_Java.Exe02;

public class Main {
    public static void main(String[] args) {
        Post post1 = new Post("Ícaro", "Estudando aqui, ó");
        PostFoto postFoto = new PostFoto("Bárbara", "Curtindo uma prainha", "Preto e Branco");
        PostVideo postVideo = new PostVideo("Pedrão", "Vídeozin de FF", 55);

        Post[] posts = {post1, postFoto, postVideo};

        for (int i = 0; i < 6; i++) {
            post1.curtir();
        }

        for (int i = 0; i < 6; i++) {
            postFoto.curtir();
        }

        for (int i = 0; i < 6; i++) {
            postVideo.curtir();
        }

        //Campeão
        Post campeao = post1;
        if (postFoto.engajamento() > campeao.engajamento()) {
            campeao = postFoto;
        }
        if (postVideo.engajamento() > campeao.engajamento()) {
            campeao = postVideo;
        }

        System.out.println("PAINEL DE ENGAJAMENTO\n");

        for (Post postAtual : posts) {
            System.out.printf("POST1: Autor: %s | Texto: %s | Engajamento: %d\n",
                    postAtual.getAutor(), postAtual.getTexto(), postAtual.engajamento());
        }

        System.out.printf("Autor do texto campeão: %s | Curtidas: %d", campeao.getAutor(), campeao.engajamento());
    }
}

/* RESPOSTA:
Ao tirar a chamada super(autor, texto) do PostFoto, o compilador criar,
automaticamente, um construtor vazio.
Como na classe mãe não havia nenhum construtor vazio,
o Java gera um erro dizendo que o construtor não foi encontrado
*/
