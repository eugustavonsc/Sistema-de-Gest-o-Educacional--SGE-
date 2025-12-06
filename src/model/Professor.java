package model;

public class Professor extends Usuario {
    private String especialidade;
    private String registro;

    // Atualizamos o construtor
    public Professor(String nome, String login, String senha, String especialidade, String registro) {
        super(nome, login, senha);
        this.especialidade = especialidade;
        this.registro = registro;
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("Relatório de PROFESSOR: " + getNome() + " | Especialidade: " + especialidade + " | Registro: " + registro);
    }

    @Override
    public String toString() {
        return "Prof. " + nome + " [" + especialidade + "]";
    }
}