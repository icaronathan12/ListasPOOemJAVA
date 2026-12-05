package Lista3_Java.Exe06;

public class Album {
    private Figurinha[] coladas;
    private Figurinha[] repetidas;
    private int qtdColadas;
    private int qtdRepetidas;

    public Album() {
        this.coladas = new Figurinha[30]; //Álbum de 30 figurinhas
        this.repetidas = new Figurinha[30]; //Espaço para repetidas
        this.qtdColadas = 0;
        this.qtdRepetidas = 0;
    }

    public boolean colar(Figurinha f) {
        //Verifica se já está colada no álbum usando o equals:
        for (int i = 0; i < qtdColadas; i++) {
            if (coladas[i].equals(f)) {
                //Já tem no álbum, vai para o array de repetidas:
                if (qtdRepetidas < repetidas.length) {
                    repetidas[qtdRepetidas] = f;
                    qtdRepetidas++;
                }
                return false; //Recusada no álbum principal
            }
        }

        //Se já tem nas repetidas também, adiciona nas repetidas:
        for (int i = 0; i < qtdRepetidas; i++) {
            if (repetidas[i].equals(f)) {
                if (qtdRepetidas < repetidas.length) {
                    repetidas[qtdRepetidas] = f;
                    qtdRepetidas++;
                }
                return false;
            }
        }

        //Se não tem nem no álbum nem nas repetidas, cola no álbum:
        if (qtdColadas < coladas.length) {
            coladas[qtdColadas] = f;
            qtdColadas++;
            return true;
        }
        return false;
    }

    public double percentualCompleto() {
        return (qtdColadas / 30.0) * 100.0;
    }

    public void trocar(Album outro) {
        //Tenta trocar as repetidas deste álbum pelas que faltam no outro:
        for (int i = 0; i < this.qtdRepetidas; i++) {
            Figurinha rep = this.repetidas[i];
            if (rep == null) continue;

            //Verifica se o outro álbum já tem essa figurinha:
            boolean outroTem = false;
            for (int j = 0; j < outro.qtdColadas; j++) {
                if (outro.coladas[j].equals(rep)) {
                    outroTem = true;
                    break;
                }
            }

            //Se o outro não tem, e este álbum pode dar (simulando a doação da repetida):
            //Verifica se o álbum falta alguma repetida do outro:
            if (!outroTem) {
                //Procura se o outro álbum tem alguma repetida que FALTA no álbum:
                for (int k = 0; k < outro.qtdRepetidas; k++) {
                    Figurinha repOutro = outro.repetidas[k];
                    if (repOutro == null) continue;

                    //Verifica se já tem essa do outro:
                    boolean nosTemos = false;
                    for (int m = 0; m < this.qtdColadas; m++) {
                        if (this.coladas[m].equals(repOutro)) {
                            nosTemos = true;
                            break;
                        }
                    }

                    if (!nosTemos) {
                        //Realiza a troca virtual: adiciona no nosso e tira das repetidas do outro (e vice-versa):
                        this.coladas[this.qtdColadas] = repOutro;
                        this.qtdColadas++;

                        outro.coladas[outro.qtdColadas] = rep;
                        outro.qtdColadas++;

                        //Remove as repetidas trocadas (simplificado zerando a posição):
                        this.repetidas[i] = null;
                        outro.repetidas[k] = null;
                        break;
                    }
                }
            }
        }
    }

    public void imprimirAlbum() {
        System.out.println("--- FIGURINHAS COLADAS NO ÁLBUM ---");
        if (qtdColadas == 0) {
            System.out.println("Álbum vazio.");
        } else {
            for (int i = 0; i < qtdColadas; i++) {
                System.out.println("  " + coladas[i].toString());
            }
        }
        System.out.printf("Progresso: %.1f%% completo (%d/30)\n", percentualCompleto(), qtdColadas);
    }
}
