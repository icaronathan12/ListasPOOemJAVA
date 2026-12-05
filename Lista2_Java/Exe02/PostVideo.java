package Lista2_Java.Exe02;

public class PostVideo extends Post{
    private int duracaoSegundos;

    //Construtor normal:
    public PostVideo(String autor, String texto, int duracaoSegundos){
        super(autor, texto);
        this.duracaoSegundos = duracaoSegundos;
    }

    //Construtor predefinido:
    public PostVideo(String autor, String texto){
        this(autor,texto, 15);
    }

    @Override
    public int engajamento(){
        int bonus = this.duracaoSegundos/10;

        return getCurtidas() + bonus;
    }

    public int getDuracaoSegundos(){
        return duracaoSegundos;
    }
}
