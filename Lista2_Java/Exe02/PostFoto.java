package Lista2_Java.Exe02;

public class PostFoto extends Post{
    private String filtro;

    public PostFoto(String autor, String texto, String filtro){
        super(autor, texto);
        this.filtro = filtro;
    }

    @Override
    public int engajamento(){
        return getCurtidas() * 2;
    }

    public String getFiltro(){
        return filtro;
    }
}
