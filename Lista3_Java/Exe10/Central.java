package Lista3_Java.Exe10;

public class Central {
    private VeiculoCompartilhado[] frota;

    public Central(VeiculoCompartilhado[] frota) {
        this.frota = frota;
    }

    public boolean alugar(Usuario u, String codigo, int minutos) {
        return alugar(u, codigo, minutos, null);
    }

    public boolean alugar(Usuario u, String codigo, int minutos, String cupom) {
        //Acha o veículo pelo código usando acesso direto ao atributo protected 'codigo':
        VeiculoCompartilhado veiculo = null;
        for (VeiculoCompartilhado v : frota) {
            if (v != null && v.codigo.equalsIgnoreCase(codigo)) {
                veiculo = v;
                break;
            }
        }

        if (veiculo == null) {
            System.out.println("Erro: Veículo com código " + codigo + " não foi encontrado.");
            return false;
        }

        //Exige CNH se for CarroEletrico:
        if (veiculo instanceof CarroEletrico && !u.isTemCNH()) {
            System.out.printf("Aluguel recusado: O usuário %s não possui CNH para alugar um Carro Elétrico!\n", u.getNome());
            return false;
        }

        //Verifica se pode alugar:
        if (!veiculo.podeAlugar()) {
            System.out.printf("Aluguel recusado: Veículo %s indisponível ou com bateria insuficiente.\n", veiculo.codigo);
            return false;
        }

        //Calcula a tarifa:
        double custo;
        try {
            if (cupom != null && !cupom.isEmpty()) {
                custo = veiculo.calcularTarifa(minutos, cupom);
            } else {
                custo = veiculo.calcularTarifa(minutos);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erro no cupom: " + e.getMessage());
            return false;
        }

        //Tenta cobrar o usuário:
        if (!u.pagar(custo)) {
            return false;
        }

        //Executa o aluguel: altera o atributo protected 'disponivel' direto:
        veiculo.disponivel = false;
        veiculo.consumirBateria(minutos);
        System.out.printf("Sucesso! Veículo %s alugado por %s por %d minutos. Custo total: R$ %.2f\n",
                veiculo.codigo, u.getNome(), minutos, custo);

        return true;
    }

    public VeiculoCompartilhado maisBarato(int minutos) {
        VeiculoCompartilhado maisBarato = null;
        double menorPreco = Double.MAX_VALUE;

        for (VeiculoCompartilhado v : frota) {
            //Acessando 'disponivel' diretamente:
            if (v != null && v.disponivel) {
                double preco = v.calcularTarifa(minutos);
                if (preco < menorPreco) {
                    menorPreco = preco;
                    maisBarato = v;
                }
            }
        }
        return maisBarato;
    }

    public void relatorioFrota() {
        System.out.println("\n=== RELATÓRIO FINAL DA FROTA ===");
        for (int i = 0; i < frota.length; i++) {
            if (frota[i] != null) {
                System.out.println("  " + (i + 1) + ". " + frota[i].toString());
            }
        }
    }
}
