package service;

import model.*;
import repository.DadosRepository;

public class EducacionalService {
    // Singleton do repositório
    private DadosRepository repo = DadosRepository.getInstancia();

    // 1. Cadastrar Aluno (Recebe dados primitivos e cria o objeto)
    public void cadastrarAluno(String nome, String login, String senha, String matricula) {
        // O último parâmetro é o curso de interesse (fixo aqui para simplificar)
        Aluno a = new Aluno(nome, login, senha, matricula, "Geral");
        repo.adicionarAluno(a);
        System.out.println("Service: Aluno cadastrado com sucesso!");
    }

    // 2. Cadastrar Professor
    public void cadastrarProfessor(String nome, String login, String senha, String especialidade, String registro) {
        Professor p = new Professor(nome, login, senha, especialidade, registro);
        repo.adicionarProfessor(p);
        System.out.println("Service: Professor cadastrado com sucesso!");
    }

    // 3. Cadastrar Cursos (Presencial e EAD)
    public void cadastrarCursoPresencial(String nome, String codigo, int cargaHoraria, String sala) {
        CursoPresencial cp = new CursoPresencial(nome, codigo, cargaHoraria, sala);
        repo.adicionarCurso(cp);
        System.out.println("Service: Curso Presencial cadastrado!");
    }

    public void cadastrarCursoEAD(String nome, String codigo, int cargaHoraria, String plataforma) {
        CursoEAD ce = new CursoEAD(nome, codigo, cargaHoraria, plataforma);
        repo.adicionarCurso(ce);
        System.out.println("Service: Curso EAD cadastrado!");
    }

    // 4. Criar Turma (Buscando objetos pelos índices)
    public void criarTurma(String codigoTurma, int indiceProf, int indiceCurso) {
        try {
            Professor p = repo.getProfessores().get(indiceProf);
            Curso c = repo.getCursos().get(indiceCurso);
            
            Turma t = new Turma(codigoTurma, p, c);
            repo.adicionarTurma(t);
            System.out.println("Service: Turma " + codigoTurma + " criada com sucesso.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Erro: Professor ou Curso não encontrado (Índice inválido).");
        }
    }

    // 5. Matricular Aluno (Buscando turma e aluno pelos índices)
    public void matricularAluno(int indiceTurma, int indiceAluno) {
        try {
            Turma t = repo.getTurmas().get(indiceTurma);
            Aluno a = repo.getAlunos().get(indiceAluno);
            
            t.adicionarAluno(a); // A própria turma imprime a confirmação
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Erro: Turma ou Aluno não encontrado.");
        }
    }

    // 6. Atribuir Nota
    public void atribuirNota(int indiceTurma, int indiceAluno, double valorNota) {
        try {
            Turma t = repo.getTurmas().get(indiceTurma);
            // Precisamos achar o aluno na lista global para passar a referência correta
            Aluno a = repo.getAlunos().get(indiceAluno);
            
            Avaliacao av = new Avaliacao("Avaliação Geral");
            av.atribuirNota(valorNota); // Validação de 0 a 10 acontece aqui dentro
            
            t.registrarNota(a, av);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Erro: Índices inválidos.");
        }
    }

    // 7. Gerar Relatórios Gerais
    public void gerarRelatoriosGerais() {
        System.out.println("\n--- RELATÓRIOS GERAIS DO SISTEMA ---");
        
        System.out.println("\n>> ALUNOS:");
        for (Aluno a : repo.getAlunos()) {
            a.gerarRelatorio();
        }

        System.out.println("\n>> PROFESSORES:");
        for (Professor p : repo.getProfessores()) {
            p.gerarRelatorio();
        }

        System.out.println("\n>> CURSOS:");
        for (Curso c : repo.getCursos()) {
            c.gerarRelatorio();
        }

        System.out.println("\n>> TURMAS:");
        for (Turma t : repo.getTurmas()) {
            t.resumoTurma();
        }
    }

    // Inicializar dados para testes rápidos
    public void inicializarDadosFicticios() {
        cadastrarAluno("Aluno Teste", "teste", "123", "2024001");
        cadastrarProfessor("Prof. Teste", "prof", "123", "Java", "REG01");
        cadastrarCursoPresencial("Java Básico", "JB01", 40, "Lab 1");
    }
}