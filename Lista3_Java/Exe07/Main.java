package Lista3_Java.Exe07;

public class Main {
    public static void main(String[] args) {
        //Montando um array com duas criaturas de cada elemento:
        Criatura[] torneio = {
                new CriaturaFogo("Flametongue", 500, 40),
                new CriaturaFogo("Magmar", 520, 35),
                new CriaturaAgua("Aquarius", 480, 45),
                new CriaturaAgua("Tsunami", 510, 38),
                new CriaturaPlanta("Sylvan", 490, 42),
                new CriaturaPlanta("FloraSul", 530, 36)
        };

        System.out.println("=== INÍCIO DO TORNEIO DE BATALHA ELEMENTAL ===");

        //Todas atacam todas uma vez (exceto a si mesmas):
        for (int i = 0; i < torneio.length; i++) {
            for (int j = 0; j < torneio.length; j++) {
                if (i != j) {
                    System.out.println("\n--- Turno de ataque ---");
                    torneio[i].atacar(torneio[j]);
                }
            }
        }

        System.out.println("\n=== RANKING FINAL POR VIDA RESTANTE ===");

        //Ordenando o ranking da maior vida para a menor (Bubble Sort):
        for (int i = 0; i < torneio.length - 1; i++) {
            for (int j = i + 1; j < torneio.length; j++) {
                if (torneio[i].vida < torneio[j].vida) {
                    Criatura temp = torneio[i];
                    torneio[i] = torneio[j];
                    torneio[j] = temp;
                }
            }
        }

        for (int i = 0; i < torneio.length; i++) {
            System.out.printf("%dº Lugar: %s (%s) - Vida Restante: %d\n",
                    (i + 1), torneio[i].nome, torneio[i].getClass().getSimpleName(), torneio[i].vida);
        }
    }
}

/* RESPOSTA:

O método atacar() consegue invocar os comportamentos específicos de cada subclasse graças ao despacho dinâmico (dynamic dispatch)
e à palavra-chave 'this'.
Quando a criatura chama 'atacar()', o 'this' dentro do método aponta para o objeto real que está executando a ação (por exemplo, uma `CriaturaFogo`).
Portanto, quando o código executa `this.grito()` e 'this.multiplicador(alvo)', o Java avalia em tempo de execução qual é o tipo real
do objeto 'this' e desvia a chamada para o método sobrescrito correspondente daquela subclasse, garantindo o polimorfismo completo
mesmo o método `atacar()` tendo sido escrito uma única vez na classe mãe 'Criatura'.
*/