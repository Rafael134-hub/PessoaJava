import java.time.LocalDate;
import java.time.Period;

public class Pessoa {
    private  String nome;
    private LocalDate dataNascimento;
    private double altura;
    private double peso;
    private TipoSanguineo tipoSanguineo;
    private Endereco endereco;

    public Pessoa(String nome, LocalDate dataNascimento, double altura, double peso, TipoSanguineo tipoSanguineo, Endereco endereco){
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.altura = altura;
        this.peso  = peso;
        this.tipoSanguineo = tipoSanguineo;
        this.endereco = endereco;
    }

    public int calcularIdade(){
        LocalDate dataAtual = LocalDate.now();
        Period diferenca = Period.between(this.dataNascimento, dataAtual);
        return diferenca.getYears();
    }

    public static void pessoaMaisVelha(Pessoa pessoa1, Pessoa pessoa2){
        if(pessoa1.dataNascimento.isAfter(pessoa2.dataNascimento)){
            System.out.println("A pessoa " + pessoa2.nome + " é mais velha que " + pessoa1.nome);
        } else if(pessoa2.dataNascimento.isAfter(pessoa1.dataNascimento)) {
            System.out.println("A pessoa " + pessoa1.nome + " é mais velha que " + pessoa2.nome);
        } else {
            System.out.println("A pessoa " + pessoa2.nome + " possui a mesma idade que " + pessoa1.nome);
        }
    }

    public String getNome(){
        return this.nome;
    }

    public LocalDate getDataNascimento(){
        return this.dataNascimento;
    }

    public double getAltura(){
        return this.altura;
    }

    public double getPeso(){
        return this.peso;
    }

    public TipoSanguineo getTipoSanguineo(){
        return this.tipoSanguineo;
    }

    public Endereco getEndereco(){
        return this.endereco;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setDataNascimento(LocalDate dataNascimento){
        LocalDate dataAtual = LocalDate.now();

        if (dataNascimento == null) {
            throw new IllegalArgumentException("Data de nascimento não pode ser nula.");
        }

        if(dataNascimento.isAfter(dataAtual)){
            throw new IllegalArgumentException("Data informada inválida, informe um valor no passado.");
        } else {
            this.dataNascimento = dataNascimento;
        }
    }

    public void setAltura(double altura){
        this.altura = altura;
    }

    public void setPeso(double peso){
        this.peso = peso;
    }

    public void setTipoSanguineo(TipoSanguineo tipoSanguineo){
        this.tipoSanguineo =  tipoSanguineo;
    }

    public void setEndereco(Endereco endereco){
        this.endereco =  endereco;
    }

    @Override
    public String toString(){
        return "A pessoa chamada(o) " + nome + " nascido em " + dataNascimento + " com a altura " + altura + " com o peso " + peso + " possuindo o tipo sanguineo " + tipoSanguineo + " e vive n" + endereco;
    }

    public void apresentar(){
        int idade = calcularIdade();
        System.out.println("Olá, meu nome é " + nome + " e tenho " + idade);
    }
}