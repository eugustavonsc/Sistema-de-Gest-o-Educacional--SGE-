package repository;

import model.*; // Importa todas as classes do pacote model
import java.util.ArrayList;
import java.util.List;

public class DadosRepository {
    // SINGLETON: Garante que só existe UM banco de dados na memória
    private static DadosRepository instancia;
    
    private List<Aluno> alunos;
    private List<Professor> professores;
    private List<Curso> cursos;
    private List<Turma> turmas;

    // Construtor privado: Ninguém de fora pode dar "new DadosRepository()"
    private DadosRepository() {
        this.alunos = new ArrayList<>();
        this.professores = new ArrayList<>();
        this.cursos = new ArrayList<>();
        this.turmas = new ArrayList<>();
    }

    // Método estático para pegar a única instância disponível
    public static DadosRepository getInstancia() {
        if (instancia == null) {
            instancia = new DadosRepository();
        }
        return instancia;
    }

    // Métodos para adicionar dados
    public void adicionarAluno(Aluno a) { alunos.add(a); }
    public void adicionarProfessor(Professor p) { professores.add(p); }
    public void adicionarCurso(Curso c) { cursos.add(c); }
    public void adicionarTurma(Turma t) { turmas.add(t); }

    // Métodos para ler dados (Getters das listas)
    public List<Aluno> getAlunos() { return alunos; }
    public List<Professor> getProfessores() { return professores; }
    public List<Curso> getCursos() { return cursos; }
    public List<Turma> getTurmas() { return turmas; }
}