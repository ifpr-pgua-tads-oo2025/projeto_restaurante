public class Usuario{

    //atributos
    String nome;
    String email;
    String telefone;
    double saldo;

    public boolean inserirSaldo(double valor){
        if(valor > 0){
            saldo = saldo + valor;
            return true;
        }else{
            return false;
        }
        
    }

    public String toString(){
        String retorno = "";

        retorno = "Nome:"+nome;
        retorno += "\nEmail:"+email;
        retorno += "\nTelefone:"+telefone;
        retorno += "\nSaldo(R$):"+saldo;

        return retorno;
    }

}