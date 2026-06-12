import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        AlunoHashTable tabela = new AlunoHashTable();
        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n===== TABELA HASH DE ALUNOS =====");
            System.out.println("1 - Inserir / Atualizar aluno");
            System.out.println("2 - Buscar aluno");
            System.out.println("3 - Remover aluno");
            System.out.println("4 - Verificar se aluno existe");
            System.out.println("5 - Ver quantidade de alunos");
            System.out.println("6 - Verificar se a tabela está vazia");
            System.out.println("7 - Limpar toda a tabela");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Nome do aluno: ");
                    String nomeInserir = scanner.nextLine();

                    System.out.print("Curso: ");
                    String cursoInserir = scanner.nextLine();

                    System.out.print("Idade: ");
                    int idadeInserir = scanner.nextInt();
                    scanner.nextLine();

                    Aluno novoAluno = new Aluno(nomeInserir, cursoInserir, idadeInserir);
                    tabela.put(nomeInserir, cursoInserir, idadeInserir, novoAluno);
                    System.out.println("Aluno inserido com sucesso!");
                    break;

                case 2:
                    System.out.print("Nome do aluno: ");
                    String nomeBuscar = scanner.nextLine();

                    System.out.print("Curso: ");
                    String cursoBuscar = scanner.nextLine();

                    System.out.print("Idade: ");
                    int idadeBuscar = scanner.nextInt();
                    scanner.nextLine();

                    Aluno encontrado = tabela.get(nomeBuscar, cursoBuscar, idadeBuscar);
                    if (encontrado != null) System.out.println("Aluno encontrado -> " + encontrado);
                    else                    System.out.println("Aluno não encontrado.");
                    break;

                case 3:
                    System.out.print("Nome do aluno: ");
                    String nomeRemover = scanner.nextLine();

                    System.out.print("Curso: ");
                    String cursoRemover = scanner.nextLine();

                    System.out.print("Idade: ");
                    int idadeRemover = scanner.nextInt();
                    scanner.nextLine();

                    boolean removido = tabela.remove(nomeRemover, cursoRemover, idadeRemover);
                    if (removido) System.out.println("Aluno removido com sucesso!");
                    else          System.out.println("Aluno não encontrado para remoção.");
                    break;

                case 4:
                    System.out.print("Nome do aluno: ");
                    String nomeVerificar = scanner.nextLine();

                    System.out.print("Curso: ");
                    String cursoVerificar = scanner.nextLine();

                    System.out.print("Idade: ");
                    int idadeVerificar = scanner.nextInt();
                    scanner.nextLine();

                    boolean existe = tabela.containsKey(nomeVerificar, cursoVerificar, idadeVerificar);
                    System.out.println(existe ? "Aluno existe na tabela." : "Aluno não existe na tabela.");
                    break;

                case 5:
                    System.out.println("Total de alunos armazenados: " + tabela.size());
                    break;

                case 6:
                    System.out.println(tabela.isEmpty() ? "A tabela está vazia." : "A tabela possui alunos.");
                    break;

                case 7:
                    tabela.clear();
                    System.out.println("Tabela limpa com sucesso!");
                    break;

                case 0:
                    System.out.println("Encerrando o programa!");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }

        scanner.close();
    }
}
