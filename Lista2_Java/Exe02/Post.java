package Lista2_Java.Exe02;

public class Post {
    private String autor;
    private String texto;
    private int curtidas;

    public Post(String autor, String texto){
        this.autor = autor;
        this.texto = texto;
        this.curtidas = 0;
    }

    public void curtir(){
        this.curtidas++;
    }

    public int engajamento(){
        return this.curtidas;
    }

    //Criação dos Getters:
    public String getAutor() {
        return autor;
    }

    public String getTexto() {
        return texto;
    }

    public int getCurtidas() {
        return curtidas;
    }
}