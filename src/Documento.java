import java.time.LocalDate;

public abstract class Documento {
    private String numero;
    private LocalDate dataEmissao;

    public Documento(
            String numero,
            LocalDate dataEmissao
    ){
        this.numero = numero;
        this.dataEmissao = dataEmissao;
    }

    public String getNumero(){
        return numero;
    }

    public LocalDate getDataEmissao(){
        return getDataEmissao();
    }

    public void setNumero(String numero){
        this.numero = numero;
    }

    public void setDataEmissao(LocalDate dataEmissao){
        this.dataEmissao = dataEmissao;
    }

    public abstract boolean validar();
}
