package Lista1_Java.Exe13;

public class Main {
    public static void main(String[] args) {

        //Criando um objeto válido:
        try{
            PerfilGamer perfil1 = new PerfilGamer("Inácio","inacioo@gmail.com", 33);
            System.out.println("Perfil Criado com sucesso!");
            System.out.println(perfil1.exibirPerfil());
        } catch (IllegalArgumentException e){
            System.out.printf("Erro: %s", e.getMessage());
        }
        System.out.println();

        //Criando objeto inválido (espaço no nome):
        try{
            PerfilGamer perfil2 = new PerfilGamer("Xx Pro Player xX", "pro@gmail.com", 10);
            System.out.println(perfil2.exibirPerfil());
        } catch (IllegalArgumentException e){
            System.out.printf("Exceção capturada: %s", e.getMessage());
        }
        System.out.println();

        //Criando objeto inválido (sem '@'):
        try{
            PerfilGamer perfil3 = new PerfilGamer("Showww", "showwwgmail.com", 70);
            System.out.println(perfil3.exibirPerfil());
        } catch (IllegalArgumentException e){
            System.out.printf("Exceção capturada: %s", e.getMessage());
        }
        System.out.println();

        //Criando objeto inválido (nível fora de 1 a 100):
        try{
            PerfilGamer perfil4 = new PerfilGamer("nathanzin", "nathanzin@gmail.com", 130);
            System.out.println(perfil4.exibirPerfil());
        } catch (IllegalArgumentException e){
            System.out.printf("Exceção capturada: %s", e.getMessage());
        }
    }
}