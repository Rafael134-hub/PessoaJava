import java.time.LocalDate;

public class Rg extends Documento{
    private String orgaoEmissor;

    public Rg(
            String numero,
            LocalDate dataEmissao,
            String orgaoEmissor
    ){
        super(numero, dataEmissao);
        this.orgaoEmissor = orgaoEmissor;
    }

    public String getOrgaoEmissor(){
        return  orgaoEmissor;
    }

    public void setOrgaoEmissor(String orgaoEmissor){
        this.orgaoEmissor = orgaoEmissor;
    }

    @Override
    public boolean validar() {
        return LocalDate.now().minusYears(10).isBefore(this.getDataEmissao());
    }
}
