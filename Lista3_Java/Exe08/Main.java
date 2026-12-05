package Lista3_Java.Exe08;

public class Main {
    public static void main(String[] args) {
        //MONTANDO A SESSAO COM 6 INGRESSOS:
        Ingresso[] sessao = {
                new Ingresso("Avatar 2", "A5"),
                new MeiaEntrada("Avatar 2", "A6", "estudante"),
                new Ingresso3D("Duna Parte 2", "C10"),
                new IngressoIMAX("Interestelar", "E12"),
                new MeiaEntrada("Interestelar", "E13", "idoso"),
                new Ingresso3D("Duna Parte 2", "C11")
        };

        //Faturamento no Sábado (tercaPromocional = false):
        double faturamentoSabado = 0;
        for (Ingresso ingressoAtual : sessao) {
            faturamentoSabado += ingressoAtual.calcularPreco(false);
        }
        System.out.printf("Faturamento no Sábado (Preço Base R$ %.2f): R$ %.2f\n", Ingresso.precoBase, faturamentoSabado);

        //Faturamento na Terça Promocional (tercaPromocional = true):
        double faturamentoTerca = 0;
        for (Ingresso ingressoAtual : sessao) {
            faturamentoTerca += ingressoAtual.calcularPreco(true);
        }
        System.out.printf("Faturamento na Terça (Preço Base R$ %.2f): R$ %.2f\n", Ingresso.precoBase, faturamentoTerca);

        //Mudando o precoBase estático para 35.00:
        System.out.println("\n=== ALTERANDO PREÇO BASE PARA R$ 35.00 ===");
        Ingresso.precoBase = 35.00;

        //Recalculando Sábado:
        double faturamentoSabadoNovo = 0;
        for (Ingresso ingressoAtual : sessao) {
            faturamentoSabadoNovo += ingressoAtual.calcularPreco(false);
        }
        System.out.printf("Faturamento no Sábado (Novo Preço R$ %.2f): R$ %.2f\n", Ingresso.precoBase, faturamentoSabadoNovo);

        //Recalculando Terça:
        double faturamentoTercaNovo = 0;
        for (Ingresso ingressoAtual : sessao) {
            faturamentoTercaNovo += ingressoAtual.calcularPreco(true);
        }
        System.out.printf("Faturamento na Terça (Novo Preço R$ %.2f): R$ %.2f\n", Ingresso.precoBase, faturamentoTercaNovo);
    }
}

/* RESPOSTA:

Quando chamamos 'calcularPreco(true)' em um objeto 'IngressoIMAX', o Java primeiro executa o método sobrecarregado
'calcularPreco(boolean)' que está definido na classe mãe 'Ingresso' (já que ele não foi reescrito nas subclasses).
Dentro desse método da classe mãe, existe a instrução 'double preco = calcularPreco();' (a versão sem parâmetros).
Nesse exato momento, graças ao **despacho dinâmico** (*dynamic dispatch*), o Java olha para o objeto real que está executando a ação
('this', que é um 'IngressoIMAX') e desvia a execução para a versão sobrescrita de 'calcularPreco()' específica do 'IngressoIMAX'.
Portanto, a versão executada "lá dentro" é a do 'IngressoIMAX' (que calcula base + 3D + IMAX), e o valor total retornado por ela
volta para o método da classe mãe, onde finalmente recebe os 50% de desconto caso seja terça-feira.
*/
