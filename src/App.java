import java.util.Scanner;

public class App {

    private static Restaurante restaurante = new Restaurante();

    public static void cadastrarUsuarios(){
        
        Usuario usuario1 = new Usuario("121", "Teste 1", "teste1@teste.com", "121");
        restaurante.cadastrar(usuario1);

        
        Usuario usuario2 = new Usuario("122", "Teste 2", "teste2@teste.com", "122");
        restaurante.cadastrar(usuario2);
        
        Usuario usuario3 = new Usuario("123", "Teste 3", "teste3@teste.com", "123");
        restaurante.cadastrar(usuario3);
        
        Usuario usuario4 = new Usuario("121", "Teste 1", "teste1@teste.com", "121");
        restaurante.cadastrar(usuario1);
        
        System.out.println(restaurante.listarUsuarios());
    }

    public static void inserirSaldo(){
        
        restaurante.inserirSaldo("121", 10);
        
        restaurante.inserirSaldo("122", 20);
        
        restaurante.inserirSaldo("444", 10);
        
        System.out.println(restaurante.listarUsuarios());

    }

    public static void consumirSaldo(){
        
        restaurante.consumirSaldo("121", 5);
        
        restaurante.consumirSaldo("122", 5);
        
        restaurante.inserirSaldo("444", 10);
        
        System.out.println(restaurante.listarUsuarios());

    }

    public static void listarRegistros(){

        System.out.println(restaurante.listarRegistros("121"));
        System.out.println(restaurante.listarRegistros("122"));
    }


    public static void main(String[] args) {
        

        cadastrarUsuarios();
        inserirSaldo();
        consumirSaldo();
        listarRegistros();


    }
}
