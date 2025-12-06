package model;

public class CursoPresencial extends Curso {
    private String sala;

    public CursoPresencial(String nome, String codigo, int cargaHoraria, String sala) {
        // SUPER: Chama o construtor da classe pai (Curso)
        super(nome, codigo, cargaHoraria);
        this.sala = sala;
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("Relatório CURSO PRESENCIAL: " + getNome() + " (Sala Física disponível)");
    }

    @Override
    public void detalharCurso() {
        System.out.println("--- CURSO PRESENCIAL ---");
        System.out.println("Nome: " + super.nome);
        System.out.println("Carga Horária: " + super.cargaHoraria + " horas");
        System.out.println("Local: Sala " + this.sala);
        System.out.println("------------------------");
    }
}