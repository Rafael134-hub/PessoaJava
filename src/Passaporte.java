import java.time.LocalDate;

public class Passaporte extends Documento{
    private LocalDate dataValidade;

    public Passaporte(
            String numero,
            LocalDate dataEmissao,
            LocalDate dataValidade
    ){
        super(numero, dataEmissao);
        this.dataValidade = dataValidade;
    }

    public LocalDate getDataValidade(){
        return dataValidade;
    }

    public void setDataValidade(LocalDate dataValidade){
        this.dataValidade = dataValidade;
    }

    @Override
    public boolean validar() {
        return this.dataValidade.isAfter(LocalDate.now());
    }
}