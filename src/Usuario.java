import java.util.Scanner;

public class Usuario{

    private static final int MAXOPERACOES = 100;

    //atributos
    private String cpf;
    private String nome;
    private String email;
    private String telefone;
    private double saldo;
    private Log[] registros; 

    public Usuario(String cpf, String nome, String email, 
                   String telefone, double saldo){
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.saldo = saldo;
        this.registros = new Log[MAXOPERACOES];
    }

    public Usuario(String cpf, String nome, String email, String telefone){
        this.cpf = cpf;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.saldo = 0.0;
        this.registros = new Log[MAXOPERACOES];
    }


    public String getCpf(){
        return cpf;
    }


    //acesso de leitura ao nome
    public String getNome(){
        return nome;
    }


    public String getTelefone(){
        return telefone;
    }

    public void setTelefone(String telefone){
        this.telefone = telefone;
    }
    
    public Double getSaldo(){
        return saldo;
    }



    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    private void registrarOperacao(Log log){
        int i = 0;
        while(registros[i] != null){
            i+=1;
        }
        registros[i] = log;
    }


    public boolean inserirSaldo(double valor){
        
        if(valor > 0){
            saldo = saldo + valor;
            Log log = new Log(Operacao.INSERIR, valor);
            registrarOperacao(log);
            return true;
        }else{
            return false;
        }
        
    }

    public boolean consumir(double valor){
        if(saldo - valor > 0){
            Log log = new Log(Operacao.CONSUMIR, valor);
            registrarOperacao(log);
            saldo = saldo - valor;
            return true;
        }
        return false;
    }

    public Log[] getRegistros(){
        return registros;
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