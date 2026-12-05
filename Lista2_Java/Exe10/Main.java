package Lista2_Java.Exe10;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TESTANDO CADASTRO INVÁLIDO ===");
        try {
            Agente invalido = new Agente("Agent 007", 3); // Tem espaço e número
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado com sucesso: " + e.getMessage());
        }

        System.out.println("\n=== CADASTRANDO OS 4 AGENTES ===");
        Agente[] equipe = {
                new Hacker("Pixel", 4, "Python"),
                new MestreDoDisfarce("Sombra", 3, 2),
                new Piloto("Turbo", 4, "Interceptor V8"),
                new Hacker("Cipher", 5, "Java")
        };

        Agencia agenciaSecreta = new Agencia(equipe);

        System.out.println("\n=== EXECUTANDO 6 MISSÕES VARIADAS ===");
        Missao[] missoes = {
                new Missao("Cofre Suiço", "invasao", 4),
                new Missao("Infiltração na Base", "infiltracao", 3),
                new Missao("Perseguição na Estrada", "fuga", 4),
                new Missao("Roubo ao Banco", "invasao", 5),
                new Missao("Resgate Noturno", "infiltracao", 2),
                new Missao("Fuga de Helicóptero", "fuga", 5)
        };

        for (Missao m : missoes) {
            agenciaSecreta.executar(m);
        }

        //Ordenando e imprimindo o ranking por missões concluídas (Bubble Sort simples):
        for (int i = 0; i < equipe.length - 1; i++) {
            for (int j = 0; j < equipe.length - 1 - i; j++) {
                if (equipe[j].getMissoesConcluidas() < equipe[j + 1].getMissoesConcluidas()) {
                    Agente temp = equipe[j];
                    equipe[j] = equipe[j + 1];
                    equipe[j + 1] = temp;
                }
            }
        }

        System.out.println("\n===== RANKING DE AGENTES POR MISSÕES CONCLUIDAS =====");
        for (int i = 0; i < equipe.length; i++) {
            System.out.printf("%d. Codinome: %s | Tipo: %s | Missões Concluídas: %d\n",
                    (i + 1), equipe[i].getCodinome(), equipe[i].getClass().getSimpleName(), equipe[i].getMissoesConcluidas());
        }
    }
}
