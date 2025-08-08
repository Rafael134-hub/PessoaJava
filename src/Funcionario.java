import java.time.LocalDate;

public class Funcionario extends Pessoa {
    private Cargo cargo;
    private String setor;
    private double salarioHora;

    public Funcionario(
            String nome,
            LocalDate dataNascimento,
            double altura,
            double peso,
            TipoSanguineo tipoSanguineo,
            Endereco endereco,
            Cargo cargo,
            String setor,
            double salarioHora
    ){
        super(nome, dataNascimento, altura, peso, tipoSanguineo, endereco);
        this.cargo = cargo;
        this.setor = setor;
        this.salarioHora = salarioHora;
    }

    public Cargo getCargo(){
        return this.cargo;
    }

    public String getSetor(){
        return this.setor;
    }

    public Double getSalarioHora(){
        return this.salarioHora;
    }

    public void setCargo(Cargo cargo){
        this.cargo = cargo;
    }

    public void setSetor(String setor){
        this.setor = setor;
    }

    public void setSalarioHora(Double salarioHora){
        this.salarioHora = salarioHora;
    }

    public double calcularSalario(int horasTrabalhadas){
        return this.salarioHora * horasTrabalhadas;
    }

    public double calcularSalario(int horasTrabalhadas, double desconto){
        return (this.salarioHora * horasTrabalhadas) - (this.salarioHora * horasTrabalhadas * (desconto / 100.00));
    }

    @Override
    public String toString(){
        return super.toString() + ", também possui o cargo " + cargo + ", trabalha no setor " + setor + " e recebe " + salarioHora + " por hora";
    }

    @Override
    public void apresentar(){
        int idade = calcularIdade();
        System.out.println("Olá, meu nome é " + this.getNome() + ", sou " + cargo + " e tenho " + idade);
    }
}
