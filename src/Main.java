import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nomePessoa = "";
        double alturaPessoa = 0;
        double pesoPessoa = 0;
        int opcaoTipoSanguineo;
        LocalDate dataNascimentoPessoa;
        String dataNascimentoString = "";
        TipoSanguineo tipoSanguineo = TipoSanguineo.AB_NEGATIVO;
        String ruaPessoa = "";
        int numeroPessoa = 0;
        String cidadePessoa = "";
        String estadoPessoa = "";
        String setor = "";
        Cargo cargo = Cargo.APRENDIZ;
        double salarioHoraPessoa = 0;

        System.out.println("Informe o nome da pessoa: ");
        nomePessoa = scanner.nextLine();

        System.out.println("Informe a altura da pessoa: ");
        alturaPessoa = Double.parseDouble(scanner.nextLine());

        System.out.println("Informe o peso da pessoa: ");
        pesoPessoa = Double.parseDouble(scanner.nextLine());

        System.out.println("Informe a data de nascimento da pessoa:");
        dataNascimentoString = scanner.nextLine();

        dataNascimentoPessoa = LocalDate.parse(dataNascimentoString);

        System.out.println("Informe  qual o tipo sanguineo da pessoa:\n1 - O+\n2 - O-\n3 - A+\n4 - A-\n5 - B+\n6 - B-\n7 - AB+\n8 - AB-\nInforme o número do tipo sanguineo:");
        opcaoTipoSanguineo = Integer.parseInt(scanner.nextLine());

        if(opcaoTipoSanguineo == 1){
            tipoSanguineo = TipoSanguineo.O_POSITIVO;
        } else if(opcaoTipoSanguineo == 2){
            tipoSanguineo = TipoSanguineo.O_NEGATIVO;
        } else if(opcaoTipoSanguineo == 3){
            tipoSanguineo = TipoSanguineo.A_POSITIVO;
        } else if(opcaoTipoSanguineo == 4){
            tipoSanguineo = TipoSanguineo.A_NEGATIVO;
        } else if(opcaoTipoSanguineo == 5){
            tipoSanguineo = TipoSanguineo.B_POSITIVO;
        } else if(opcaoTipoSanguineo == 6){
            tipoSanguineo = TipoSanguineo.B_NEGATIVO;
        } else if(opcaoTipoSanguineo == 7){
            tipoSanguineo = TipoSanguineo.AB_POSITIVO;
        } else if(opcaoTipoSanguineo == 8){
            tipoSanguineo = TipoSanguineo.AB_NEGATIVO;
        }

        System.out.println("Informe a rua da pessoa: ");
        ruaPessoa = scanner.nextLine();

        System.out.println("Informee o número da rua da pessoa: ");
        numeroPessoa = Integer.parseInt(scanner.nextLine());

        System.out.println("Informe a cidade da pessoa: ");
        cidadePessoa = scanner.nextLine();

        System.out.println("Informe o estado da pessoa: ");
        estadoPessoa = scanner.nextLine();

        System.out.println("Informe o setor da pessoa: ");
        setor =  scanner.nextLine();

        System.out.println("Informe o salário por hora da pessoa: ");
        salarioHoraPessoa = Double.parseDouble(scanner.nextLine());

        System.out.println("Informe qual o cargo da pessoa:\n1 - Aprendiz\n2 - Estagiário\n3 - Efetivo\n4 -Gerente\nInforme o número da opção: ");
        int opcaoCargo = Integer.parseInt(scanner.nextLine());

        if(opcaoTipoSanguineo == 1){
            cargo = Cargo.APRENDIZ;
        } else if(opcaoTipoSanguineo == 2){
            cargo = Cargo.ESTAGIARIO;
        } else if(opcaoTipoSanguineo == 3){
            cargo = Cargo.EFETIVO;
        } else if(opcaoTipoSanguineo == 4){
            cargo = Cargo.GERENTE;
        }

        Endereco endereco1 = new Endereco(ruaPessoa, numeroPessoa, cidadePessoa, estadoPessoa);
        Endereco endereco2 = new Endereco("Rua linda", 24, "Pindamonhogaba", "São Paulo");

        Pessoa pessoa1 = new Pessoa(nomePessoa, dataNascimentoPessoa, alturaPessoa, pesoPessoa, tipoSanguineo, endereco1);
        Pessoa pessoa2 = new Pessoa("Carolline", LocalDate.parse("2007-12-23"), 1.76, 99, TipoSanguineo.AB_POSITIVO, endereco2);

        Funcionario funcionario1 = new Funcionario(nomePessoa, dataNascimentoPessoa, alturaPessoa, pesoPessoa, tipoSanguineo, endereco1, cargo, setor, salarioHoraPessoa);
        Funcionario funcionario2 = new Funcionario("Lucinda", dataNascimentoPessoa, alturaPessoa, pesoPessoa, tipoSanguineo, endereco1, cargo, setor, salarioHoraPessoa);
        Funcionario funcionario3 = new Funcionario("Augustina", dataNascimentoPessoa, alturaPessoa, pesoPessoa, tipoSanguineo, endereco1, cargo, setor, salarioHoraPessoa);

        ArrayList<Funcionario> funcionarios = new ArrayList<Funcionario>();
        funcionarios.add(funcionario1);
        funcionarios.add(funcionario2);
        funcionarios.add(funcionario3);

        Chefe chefe = new Chefe("Euclides", dataNascimentoPessoa, alturaPessoa, pesoPessoa, tipoSanguineo, endereco1, cargo, setor, 455000, funcionarios);

        System.out.println("A pessoa " + pessoa1.getNome() + " tem " + pessoa1.getPeso()+ " kg, " + pessoa1.getAltura() + " de altura e " + pessoa1.calcularIdade() + " anos de idade e mora em " + pessoa1.getEndereco().getRua());
        Pessoa.pessoaMaisVelha(pessoa1, pessoa2);

        System.out.println(pessoa1);

        pessoa1.setAltura(2.99);
        System.out.println("Altura da pessoa " +  pessoa1.getNome() + " alterada para " + pessoa1.getAltura());

        System.out.println("PRINTS: ");
        System.out.println(funcionario3);
        System.out.println(chefe);
        chefe.removeFuncionario(1);
        System.out.println(chefe.getFuncionarios().size());
        pessoa2.apresentar();
        funcionario1.apresentar();
        chefe.apresentar();

        System.out.println(funcionario1.calcularSalario(200));
        System.out.println(funcionario1.calcularSalario(200, 20.0));

        System.out.println(chefe.calcularSalario(200));
        System.out.println(chefe.calcularSalario(200, 20.0));
    }
}