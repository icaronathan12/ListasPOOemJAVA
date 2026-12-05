package Lista1_Java.Exe04;

public class Jogador {
    private String nickname;
    private int abates;
    private double danoCausado;

    public Jogador(String nickname, int abates, double danoCausado){
        this.nickname = nickname;
        this.abates = abates;
        this.danoCausado = danoCausado;
    }

    public Jogador(){}

    //Getters:
    public String getNickname(){
        return nickname;
    }
    public int getAbates(){
        return abates;
    }
    public double getDanoCausado(){
        return danoCausado;
    }

    //Setters:
    public void setNickname(String nickname){
        this.nickname = nickname;
    }

    public void setAbates(int abates) {
        this.abates = abates;
    }

    public void setDanoCausado(double danoCausado) {
        this.danoCausado = danoCausado;
    }

}