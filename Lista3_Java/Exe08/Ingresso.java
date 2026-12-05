package Lista3_Java.Exe08;

public class Ingresso {
    protected String filme;
    protected String assento;
    protected static double precoBase = 30.0;

    public Ingresso(String filme, String assento) {
        this.filme = filme;
        setAssento(assento);
    }

    public void setAssento(String assento) {
        if (assento == null || assento.length() < 2 || assento.length() > 3) {
            throw new IllegalArgumentException("Assento inválido!");
        }
        char letra = Character.toUpperCase(assento.charAt(0));
        if (letra < 'A' || letra > 'J') {
            throw new IllegalArgumentException("A letra do assento deve ser entre A e J.");
        }
        try {
            int numero = Integer.parseInt(assento.substring(1));
            if (numero < 1 || numero > 20) {
                throw new IllegalArgumentException("O número do assento deve ser entre 1 e 20.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Formato do número do assento inválido.");
        }
        this.assento = assento;
    }

    // Versão 1: Retorna o preço base:
    public double calcularPreco() {
        return precoBase;
    }

    //Versão 2 (Sobrecarga): Chama calcularPreco() e dá 50% de desconto na terça promocional:
    public double calcularPreco(boolean tercaPromocional) {
        double preco = calcularPreco(); // Aqui ocorre o polimorfismo dinâmico!
        if (tercaPromocional) {
            return preco * 0.5;
        }
        return preco;
    }
}
