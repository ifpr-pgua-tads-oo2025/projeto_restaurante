import java.time.LocalDateTime;

public class Log {
    
    private Operacao operacao;
    private double valor;
    private LocalDateTime timestamp;

    public Log(Operacao operacao, double valor){
        this.operacao = operacao;
        this.valor = valor;
        this.timestamp = LocalDateTime.now();
    }


    public Operacao getOperacao(){
        return this.operacao;
    }

    public double getValor(){
        return this.valor;
    }

    public LocalDateTime getTimestamp(){
        return this.timestamp;
    }

    public String toString(){
        String str = "";

        str += "[Op:"+operacao+ ", Valor:"+valor+", Data:"+timestamp+"]";

        return str;
    }


}
