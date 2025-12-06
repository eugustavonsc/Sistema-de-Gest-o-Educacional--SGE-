package model;

public class Avaliacao {
    private double nota;
    private String descricao; // Ex: "Prova 1", "Trabalho Final"

    public Avaliacao(String descricao) {
        this.descricao = descricao;
        this.nota = 0.0; // Inicializa com 0 por segurança
    }

    // Método com a regra de ENCAPSULAMENTO
    // Só aceita a nota se for válida.
    public void atribuirNota(double valor) {
        if (valor < 0 || valor > 10) {
            System.out.println("ERRO: Tentativa de atribuir nota inválida (" + valor + "). Mantida a nota anterior.");
        } else {
            this.nota = valor;
            System.out.println("Sucesso: Nota " + valor + " atribuída à " + descricao);
        }
    }

    public double getNota() {
        return nota;
    }

    public String getDescricao() {
        return descricao;
    }
}