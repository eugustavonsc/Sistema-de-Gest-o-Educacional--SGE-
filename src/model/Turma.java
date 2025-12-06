package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Turma {
    private String codigo;
    private Professor professor;
    private Curso curso;
    private List<Aluno> listaAlunos;
    private Map<Aluno, Avaliacao> diarioNotas;

    public Turma(String codigo, Professor professor, Curso curso) {
        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
        this.listaAlunos = new ArrayList<>();
        this.diarioNotas = new HashMap<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public void adicionarAluno(Aluno aluno) {
        listaAlunos.add(aluno);
        // Inicializa a nota como null ao matricular
        diarioNotas.put(aluno, null);
        System.out.println("-> Aluno " + aluno.getNome() + " matriculado na turma " + codigo);
    }

    public void registrarNota(Aluno aluno, Avaliacao avaliacao) {
        if (listaAlunos.contains(aluno)) {
            diarioNotas.put(aluno, avaliacao);
            System.out.println("Nota registrada no diário para " + aluno.getNome());
        } else {
            System.out.println("Erro: Este aluno não pertence a esta turma!");
        }
    }

    public void resumoTurma() {
        System.out.println("\n*** RESUMO DA TURMA " + codigo + " (COM NOTAS) ***");
        System.out.println("Curso: " + curso.getNome());
        System.out.println("Professor: " + professor.getNome());
        
        System.out.println("--- Diário de Classe ---");
        for (Aluno a : listaAlunos) {
            Avaliacao av = diarioNotas.get(a);
            String notaStr = (av != null) ? String.valueOf(av.getNota()) : "Sem nota";
            
            System.out.println("Aluno: " + a.getNome() + " | Nota: " + notaStr);
        }
        System.out.println("-----------------------------");
    }
}