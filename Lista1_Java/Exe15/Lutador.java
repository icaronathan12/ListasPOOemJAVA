package Lista1_Java.Exe15;

import java.util.Random;

public class Lutador {
    private int id;
    private String nome;
    private int vidaMaxima;
    private int vida;
    private int ataque;
    private int defesa;
    private int pocoes;

    private static int totalLutadores = 0;

    public Lutador(String nome, int vidaMaxima, int ataque, int defesa) {
        totalLutadores++;
        this.id = totalLutadores;

        setNome(nome);
        setVidaMaxima(vidaMaxima);
        this.vida = this.vidaMaxima;
        setAque(ataque);
        setDefesa(defesa);
        this.pocoes = 2;
    }

    //Construtor alternativo para criar um lutador equilibrado passando só o nome
    public Lutador(String nome) {
        this(nome, 100, 10, 10);
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome inválido! O nome não pode ser vazio.");
        }
        this.nome = nome;
    }

    public void setVidaMaxima(int vidaMaxima) {
        if (vidaMaxima < 50 || vidaMaxima > 150) {
            throw new IllegalArgumentException("Vida máxima inválida! Deve estar entre 50 e 150.");
        }
        this.vidaMaxima = vidaMaxima;
        if (this.vida > this.vidaMaxima) {
            this.vida = this.vidaMaxima;
        }
    }

    public void setAque(int ataque) {
        if (ataque < 1 || ataque > 20) {
            throw new IllegalArgumentException("Ataque inválido! Deve estar entre 1 e 20.");
        }
        this.ataque = ataque;
    }

    public void setDefesa(int defesa) {
        if (defesa < 1 || defesa > 20) {
            throw new IllegalArgumentException("Defesa inválida! Deve estar entre 1 e 20.");
        }
        this.defesa = defesa;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getVida() {
        return vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefesa() {
        return defesa;
    }

    public int getPocoes() {
        return pocoes;
    }

    public boolean estaVivo() {
        return this.vida > 0;
    }

    public boolean tomarPocao() {
        if (this.pocoes > 0 && this.vida < this.vidaMaxima) {
            this.vida += 30;
            if (this.vida > this.vidaMaxima) {
                this.vida = this.vidaMaxima;
            }
            this.pocoes--;
            return true;
        }
        return false;
    }

    public void atacar(Lutador alvo) {
        Random rand = new Random();
        int dano = this.ataque - alvo.defesa;
        if (dano < 1) {
            dano = 1;
        }

        //Chance de 15% de desferir um golpe crítico que dobra o dano
        boolean critico = rand.nextDouble() < 0.15;
        if (critico) {
            dano *= 2;
        }

        alvo.vida -= dano;
        if (alvo.vida < 0) {
            alvo.vida = 0;
        }

        if (critico) {
            System.out.printf(" -> %s acerta %s com CRÍTICO! (-%d) | %s: %d/%d\n",
                    this.nome, alvo.nome, dano, alvo.nome, alvo.vida, alvo.vidaMaxima);
        } else {
            System.out.printf(" -> %s ataca %s (-%d) | %s: %d/%d\n",
                    this.nome, alvo.nome, dano, alvo.nome, alvo.vida, alvo.vidaMaxima);
        }
    }

    public void restaurar() {
        this.vida = this.vidaMaxima;
        this.pocoes = 2;
    }
}