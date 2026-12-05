package Lista1_Java.Exe13;

public class PerfilGamer {
    private String nick;
    private String email;
    private int nivel;

    public PerfilGamer(String nick, String email, int nivel) {
        setNick(nick);
        setEmail(email);
        setNivel(nivel);
    }

    //Criação dos setters:
    public void setNick(String nick){
        if (nick == null || nick.length() < 3 || nick.length() > 16 || !nick.contains(" ")){
            throw new IllegalArgumentException("Nick inválido! Deve conter de 3 a 16 caracteres e sem espaço.");
        }
        this.nick = nick;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")){
            throw new IllegalArgumentException("Email inválido! Deve conter '@'.");
        }
        this.email = email;
    }

    public void setNivel(int nivel){
        if (nivel < 1 || nivel > 100){
            throw new IllegalArgumentException("Nível inválido! Deve ser de 1 a 100.");
        }
        this.nivel = nivel;
    }

    //Criação dos getters:
    public String getNick(){
        return nick;
    }

    public int getNivel() {
        return nivel;
    }

    public String getEmail() {
        return email;
    }

    public String exibirPerfil(){
        return String.format("Perfil: %s | Email: %s | Nível: %d", nick, email, nivel);
    }
}
