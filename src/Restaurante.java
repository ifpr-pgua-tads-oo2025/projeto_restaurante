public class Restaurante {
    
    private static final int MAX_USUARIOS = 50;
    private int totalUsuarios;
    private Usuario[] usuarios;

    public Restaurante(){
        usuarios = new Usuario[MAX_USUARIOS];
        totalUsuarios = 0;
    }

    public boolean cadastrar(Usuario novo){
        for(int i=0;i<totalUsuarios;i++){
            if(usuarios[i].getCpf().equals(novo.getCpf()) || 
               usuarios[i].getEmail().equals(novo.getEmail())){
                return false;
            }
        }

        usuarios[totalUsuarios] = novo;
        totalUsuarios += 1;
        return true;
    }

    public String listarUsuarios(){
        String str = "";
        if(totalUsuarios == 0){
            str += "Nenhum usuário cadastrado!";
        }
        for(int i=0;i<totalUsuarios;i++){
            str += usuarios[i].toString()+"\n";
        }

        return str;
    }

    public boolean inserirSaldo(String cpf, double valor){
        for(int i=0;i<totalUsuarios;i++){
            if(usuarios[i].getCpf().equals(cpf)){
                usuarios[i].inserirSaldo(valor);
                return true;
            }
        }
        return false;
    }

    public boolean consumirSaldo(String cpf, double valor){
        for(int i=0;i<totalUsuarios;i++){
            if(usuarios[i].getCpf().equals(cpf)){
                usuarios[i].consumir(valor);
                return true;
            }
        }
        return false;
    }

    public String listarRegistros(String cpf){
        String str = "";
        for(int i=0;i<totalUsuarios;i++){
            if(usuarios[i].getCpf().equals(cpf)){
                Log[] registros = usuarios[i].getRegistros();
                for(int r=0;r<100 && registros[r] != null;r++){
                    str += registros[r].toString()+"\n";
                }
                return str;
            }
        }
        return "Não encontrado!";
    }




}
