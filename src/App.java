public class App {
    public static void main(String[] args) {
        
        //definição da variável
        Usuario usuario1;
        Usuario usuario2;

        //instanciar
        usuario1 = new Usuario();
        usuario2 = new Usuario();

        usuario1.nome = "Zé";
        usuario1.email = "ze@teste.com";
        usuario1.telefone = "12345";
        usuario1.saldo = 10.0;

        usuario2.nome = "Chico";
        usuario2.email = "chico@teste.com";
        usuario2.telefone = "56998";
        usuario2.saldo = 20.0;

        System.out.println("Usuario1:"+usuario1.toString());
        System.out.println("Usuario2:"+usuario2.toString());
        
        boolean retorno = usuario1.inserirSaldo(20);

        System.out.println("Usuario1:"+usuario1.toString());
        


        

    }
}
