package model;

public class CursoEAD extends Curso {
    private String plataforma;

    public CursoEAD(String nome, String codigo, int cargaHoraria, String plataforma) {
        super(nome, codigo, cargaHoraria);
        this.plataforma = plataforma;
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("Relatório CURSO EAD: " + getNome() + " (Ambiente Virtual Ativo)");
    }
     
    // POLIMORFISMO: Implementação específica para EAD
    @Override
    public void detalharCurso() {
        System.out.println("--- CURSO EAD (Online) ---");
        System.out.println("Nome: " + nome);
        System.out.println("Carga Horária: " + cargaHoraria + " horas");
        System.out.println("Acesso: " + plataforma);
        System.out.println("--------------------------");
    }
}