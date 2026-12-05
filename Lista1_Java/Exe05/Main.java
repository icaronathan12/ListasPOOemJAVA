package Lista1_Java.Exe05;

public class Main {
    public static void main(String[] args) {
        PetVirtual petzinho = new PetVirtual("Chupetão", 100, 0, 0);

        petzinho.comer();
        System.out.println(petzinho.humor());
        System.out.println();
        petzinho.brincar();
        System.out.println(petzinho.humor());
        System.out.println();
        petzinho.dormir();
        System.out.println(petzinho.humor());
        System.out.println();

    }
}
