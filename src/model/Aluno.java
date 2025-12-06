package model;

public class Aluno extends Usuario {
    private String matricula;
    private String cursoInteresse;

    public Aluno(String nome, String login, String senha, String matricula, String cursoInteresse) {
        super(nome, login, senha);
        this.matricula = matricula;
        this.cursoInteresse = cursoInteresse;
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("Relatório de ALUNO: " + getNome() + " | Matrícula: " + matricula + " | Curso: " + cursoInteresse);
    }

    @Override
    public String toString() {
        return "Aluno: " + nome + " (Mat: " + matricula + ")";
    }
}