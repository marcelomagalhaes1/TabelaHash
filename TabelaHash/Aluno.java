public class Aluno {

    String nome;
    String curso;
    int idade;

    public Aluno(String nome, String curso, int idade) {
        this.nome  = nome;
        this.curso = curso;
        this.idade = idade;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Curso: " + curso + " | Idade: " + idade;
    }
}
