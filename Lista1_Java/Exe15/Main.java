package Lista1_Java.Exe15;

public class Main {
    public static void main(String[] args) {
        //Testando a blindagem contra trapaças tentando criar um lutador com status absurdos
        try {
            System.out.println("Tentando cadastrar lutador com dados inválidos...");
            Lutador ilegal = new Lutador("Cheater", 100, 99, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Exceção capturada com sucesso: " + e.getMessage());
        }

        System.out.println("\n----------------------------------------\n");

        //Montando o plantel de lutadores da arena (um deles usando o construtor resumido)
        Lutador[] torneioLutadores = {
                new Lutador("Ragnar", 120, 15, 12),
                new Lutador("Kira", 100, 18, 8),
                new Lutador("Thorin", 140, 12, 15),
                new Lutador("Guerreiro Padrão")
        };

        //Soltando a chave do torneio para rolar a pancadaria chamando a classe Arena
        Lutador campeao = Arena.torneio(torneioLutadores);

        //Exibindo os stats finais do grande campeão
        System.out.println("\n========================================");
        System.out.println("            CAMPEÃO DA ARENA            ");
        System.out.println("========================================");
        System.out.printf("Nome: %s\n", campeao.getNome());
        System.out.printf("Vida Máxima: %d\n", campeao.getVidaMaxima());
        System.out.printf("Ataque: %d | Defesa: %d\n", campeao.getAtaque(), campeao.getDefesa());
        System.out.printf("Poções restantes: %d\n", campeao.getPocoes());
        System.out.println("========================================");
    }
}