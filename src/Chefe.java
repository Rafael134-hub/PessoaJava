import java.time.LocalDate;
import java.util.ArrayList;

public class Chefe extends Funcionario {
    ArrayList<Funcionario> funcionarios = new ArrayList<Funcionario>();

    public Chefe(
            String nome,
            LocalDate dataNascimento,
            double altura,
            double peso,
            TipoSanguineo tipoSanguineo,
            Endereco endereco,
            Cargo cargo,
            String setor,
            double salarioHora,
            ArrayList<Funcionario> funcionarios
    ){
        super(nome, dataNascimento, altura, peso, tipoSanguineo, endereco, cargo, setor, salarioHora);
        this.funcionarios = funcionarios;
    }

    public ArrayList<Funcionario> getFuncionarios(){
        return this.funcionarios;
    }

    public void setFuncionarios(ArrayList<Funcionario> funcionarios){
        this.funcionarios = funcionarios;
    }

    public Funcionario getFuncionario(int idFuncionario){
        return this.funcionarios.get(idFuncionario);
    }

    public void setFuncionario(int idFuncionario, Funcionario newFuncionario){
        this.funcionarios.set(idFuncionario, newFuncionario);
    }

    public void removeFuncionario(int idFuncionario){
        this.funcionarios.remove(idFuncionario);
    }

    public void addFuncionario(Funcionario funcionario){
        this.funcionarios.add(funcionario);
    }

    @Override
    public String toString(){
        return super.toString() + ", e possui " + funcionarios.size() + " funionários";
    }

    @Override
    public void apresentar(){
        int idade = calcularIdade();
        System.out.println("Olá, meu nome é " + this.getNome() + ", sou chefe do setor " + getSetor() + ", recebo R$" + getSalarioHora() + " por hora " + " e tenho " + idade);
    }
}

