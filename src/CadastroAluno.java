import java.util.Scanner;

public class CadastroAluno {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Solicita o número de alunos a serem cadastrados

        System.out.println("Quantos alunos deseja cadastrar?");
        int numeroDeAlunos = scanner.nextInt();

        // Criação de array de alunos
        Aluno[] alunos = new Aluno[numeroDeAlunos];

        //loop para cadastrar os alunos
        for (int i = 0; i < numeroDeAlunos; i++) {

            System.out.println("Cadastro de aluno " + (i + 1) + ": ");

            System.out.println("Nome: ");
            String nome = scanner.next();

            System.out.println("Matricula: ");
            String matricula = scanner.next();

            System.out.println("Quantidade de provas: ");
            int numeroDeNotas = scanner.nextInt();

            Aluno aluno = new Aluno(nome, matricula, numeroDeNotas);

            // adicionar as notas

            aluno.adicionarNotas(scanner);

            // armazenar o aluno no array
            alunos[i] = aluno;
        }
        // Exibir os resultados
        System.out.println("Resultado dos alunos: ");
        for (Aluno aluno : alunos) {
            aluno.exibirResultado();
            System.out.println();
        }
        scanner.close();
    }
}