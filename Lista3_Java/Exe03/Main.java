package Lista3_Java.Exe03;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TESTANDO CADASTRO INVALIDO (SALARIO < 1518.0) ===");
        try {
            Colaborador invalido = new Colaborador("Joaozinho", 900.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado com sucesso: " + e.getMessage());
        }

        System.out.println("\n=== MONTANDO A EQUIPE DO ESTUDIO ===");
        Colaborador[] colaboradores = {
                new Programador("Ana", 2500.0, 10),
                new Artista("Carlos", 2000.0, 5),
                new Estagiario("Lucas", 1800.0, 20),
                new Programador("Beatriz", 3000.0, 15)
        };

        Estudio estudio = new Estudio(colaboradores);

        System.out.println("\n--- DETALHES DOS COLABORADORES ---");
        estudio.imprimirEquipe();

        System.out.printf("\nFolha de pagamento total do mes: R$ %.2f\n", estudio.folhaTotal());

        Colaborador top = estudio.maisBemPago();
        System.out.printf("Colaborador mais bem pago: %s (R$ %.2f)\n", top.nome, top.calcularPagamento());
    }
}

/*RESPOSTA:

Nada precisa ser mudado na classe Estudio. Pois, já que a classe Estudio
interage com a classe Colaborador. Caso o DesignerDeSom seja criado,
será feito uma sobrescrita própria pra sua classe e, com isso, o Estudio
vai tratar normalmente o seu objeto.

*/
