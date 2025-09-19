import java.util.ArrayList;

public class Restaurante {
    
    private ArrayList<Usuario> usuarios;

    public Restaurante(){
        usuarios = new ArrayList<>();
    }

    public boolean cadastrar(Usuario novo){
        for(int i=0;i<usuarios.size();i++){

            Usuario atual = usuarios.get(i);

            if(atual.getCpf().equals(novo.getCpf()) || 
               atual.getEmail().equals(novo.getEmail())){
                return false;
            }
        }

        usuarios.add(novo);
        return true;
    }

    public String listarUsuarios(){
        String str = "";
        if(usuarios.size() == 0){
            str += "Nenhum usuário cadastrado!";
        }
        for(int i=0;i<usuarios.size();i++){
            str += usuarios.get(i).toString()+"\n";
        }

        return str;
    }

    public boolean inserirSaldo(String cpf, double valor){
        
        for(Usuario u:usuarios){
            if(u.getCpf().equals(cpf)){
                u.inserirSaldo(valor);
                return true;
            }
        }
        return false;
        
        /* 
        for(int i=0;i<usuarios.size();i++){
            if(usuarios.get(i).getCpf().equals(cpf)){
                usuarios.get(i).inserirSaldo(valor);
                return true;
            }
        }
        return false;
        */
    }

    public boolean consumirSaldo(String cpf, double valor){
        
        for(Usuario u:usuarios){
            if(u.getCpf().equals(cpf)){
                u.consumir(valor);
                return true;
            }
        }
        return false;
    }

    public String listarRegistros(String cpf){
        String str = "";
        for(Usuario u:usuarios){
            if(u.getCpf().equals(cpf)){
                Log[] registros = u.getRegistros();
                for(int r=0;r<100 && registros[r] != null;r++){
                    str += registros[r].toString()+"\n";
                }
                return str;
            }
        }
        return "Não encontrado!";
    }




}
