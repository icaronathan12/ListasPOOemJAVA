package Lista1_Java.Exe06;

public class Main {
    public static void main(String[] args) {
        Nave nave1 = new Nave("Carimbao", 50, 0, 0);

        nave1.mover(5,5);
        nave1.relatorio();
        System.out.println(nave1.relatorio());
        System.out.println();

        nave1.mover(30,15);
        System.out.println(nave1.relatorio());
        System.out.println();

        nave1.mover(10,2);
        System.out.println(nave1.relatorio());
    }
}
