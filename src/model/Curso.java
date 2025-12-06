package model;

public class Curso implements Relatorio {
    
    // PROTECTED: visível para as subclasses (Herança)
    protected String nome;
    protected String codigo;
    protected int cargaHoraria;

    public Curso(String nome, String codigo, int cargaHoraria) {
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
    }

    public String getNome() { return nome; }

    public void detalharCurso() {
        System.out.println("Curso Genérico: " + nome + " (" + cargaHoraria + "h)");
    }
    
    // NOVO MÉTODO FASE 6:
    // Como assinamos a interface 'Relatorio', precisamos desse método aqui.
    @Override
    public void gerarRelatorio() {
        System.out.println("Relatório de CURSO: " + nome + " | Código: " + codigo);
    }
    
    @Override
    public String toString() {
        return nome;
    }
}