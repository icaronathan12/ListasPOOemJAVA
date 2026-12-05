package Lista1_Java.Exe03;

public class Main {
    public static void main(String[] args) {
        Bau meuBau = new Bau();
        Bau bauPerdido = null;

        meuBau.acessarBau();
        System.out.println();
        if (bauPerdido != null){
            System.out.println(bauPerdido.getItem());
        } else{
            System.out.println("Nenhum baú encontrado nesta sala");
        }
    }
}

/*O java colocou:
String = null;
int e double = 0 e 0.0
boolean = false
a exception dada foi NullPointerException
*/
