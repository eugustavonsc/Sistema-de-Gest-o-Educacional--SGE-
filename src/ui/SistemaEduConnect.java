package ui;

import model.*; 
import service.EducacionalService;
import repository.DadosRepository;
import java.util.Scanner;

public class SistemaEduConnect {
    private static EducacionalService service = new EducacionalService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== SISTEMA EDUCONNECT - VERSÃO FINAL ===");
        
        // Carga inicial de dados
        service.inicializarDadosFicticios();

        int opcao = -1;
        do {
            exibirMenu();
            try {
                String entrada = scanner.nextLine();
                // Verifica se a entrada não está vazia antes de converter
                if (!entrada.isEmpty()) {
                    opcao = Integer.parseInt(entrada);
                } else {
                    opcao = -1;
                }
            } catch (NumberFormatException e) {
                opcao = -1;
            }
            
            if (opcao != 0) {
                processarOpcao(opcao);
            }
            
        } while (opcao != 0);
        
        System.out.println("Sistema encerrado com sucesso.");
    }

    private static void exibirMenu() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Cadastrar Aluno");
        System.out.println("2. Cadastrar Professor");
        System.out.println("3. Cadastrar Curso");
        System.out.println("4. Criar Turma");
        System.out.println("5. Matricular Aluno em Turma");
        System.out.println("6. Registrar Avaliação (Notas)");
        System.out.println("7. Gerar Relatórios Gerais");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void processarOpcao(int opcao) {
        try {
            switch (opcao) {
                case 1: // Cadastrar Aluno
                    System.out.print("Nome do Aluno: ");
                    String nA = scanner.nextLine();
                    System.out.print("Matrícula: ");
                    String mA = scanner.nextLine();
                    service.cadastrarAluno(nA, nA.toLowerCase().replace(" ", "."), "123", mA);
                    break;

                case 2: // Cadastrar Professor
                    System.out.print("Nome do Professor: ");
                    String nP = scanner.nextLine();
                    System.out.print("Especialidade: ");
                    String esp = scanner.nextLine();
                    System.out.print("Registro (CRM/CREA/Etc): ");
                    String reg = scanner.nextLine();
                    service.cadastrarProfessor(nP, "prof." + nP.split(" ")[0], "123", esp, reg);
                    break;

                case 3: // Cadastrar Curso
                    System.out.print("Nome do Curso: ");
                    String nC = scanner.nextLine();
                    System.out.print("Código do Curso: ");
                    String cC = scanner.nextLine();
                    System.out.print("Carga Horária: ");
                    int ch = Integer.parseInt(scanner.nextLine());
                    
                    System.out.print("Tipo [1] Presencial ou [2] EAD? ");
                    int tipo = Integer.parseInt(scanner.nextLine());
                    
                    if (tipo == 1) {
                        System.out.print("Sala de Aula: ");
                        String sala = scanner.nextLine();
                        service.cadastrarCursoPresencial(nC, cC, ch, sala);
                    } else {
                        System.out.print("Plataforma/Link: ");
                        String plat = scanner.nextLine();
                        service.cadastrarCursoEAD(nC, cC, ch, plat);
                    }
                    break;

                case 4: // Criar Turma
                    System.out.println("--- Criando Nova Turma ---");
                    listarProfessores(); 
                    System.out.print("Digite o ID do Professor: ");
                    int idxProf = Integer.parseInt(scanner.nextLine());
                    
                    listarCursos(); 
                    System.out.print("Digite o ID do Curso: ");
                    int idxCurso = Integer.parseInt(scanner.nextLine());
                    
                    System.out.print("Código da Turma (ex: 2024/1): ");
                    String codT = scanner.nextLine();
                    
                    service.criarTurma(codT, idxProf, idxCurso);
                    break;

                case 5: // Matricular
                    System.out.println("--- Matrícula ---");
                    listarTurmas(); 
                    System.out.print("Digite o ID da Turma: ");
                    int idT = Integer.parseInt(scanner.nextLine());
                    
                    listarAlunos(); 
                    System.out.print("Digite o ID do Aluno: ");
                    int idA = Integer.parseInt(scanner.nextLine());
                    
                    service.matricularAluno(idT, idA);
                    break;

                case 6: // Notas
                    System.out.println("--- Registro de Notas ---");
                    listarTurmas(); 
                    System.out.print("Digite o ID da Turma: ");
                    int idTurmaNota = Integer.parseInt(scanner.nextLine());
                    
                    listarAlunos(); 
                    System.out.print("Digite o ID do Aluno: ");
                    int idAlunoNota = Integer.parseInt(scanner.nextLine());
                    
                    System.out.print("Valor da Nota (0.0 a 10.0): ");
                    double nota = Double.parseDouble(scanner.nextLine());
                    
                    service.atribuirNota(idTurmaNota, idAlunoNota, nota);
                    break;

                case 7: // Relatórios
                    service.gerarRelatoriosGerais();
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        } catch (Exception e) {
            System.out.println("Erro ao processar dados: " + e.getMessage());
            // Limpa buffer em caso de erro de leitura de número
            // scanner.nextLine(); 
        }
    }

    // --- Métodos Auxiliares com a Correção do getInstancia() ---
    
    private static void listarAlunos() {
        System.out.println("LISTA DE ALUNOS:");
        // CORREÇÃO: getInstancia() em vez de getInstance()
        var lista = DadosRepository.getInstancia().getAlunos();
        if (lista.isEmpty()) System.out.println("(Nenhum aluno cadastrado)");
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("[" + i + "] " + lista.get(i).getNome());
        }
    }

    private static void listarProfessores() {
        System.out.println("LISTA DE PROFESSORES:");
        var lista = DadosRepository.getInstancia().getProfessores();
        if (lista.isEmpty()) System.out.println("(Nenhum professor cadastrado)");
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("[" + i + "] " + lista.get(i).getNome());
        }
    }

    private static void listarCursos() {
        System.out.println("LISTA DE CURSOS:");
        var lista = DadosRepository.getInstancia().getCursos();
        if (lista.isEmpty()) System.out.println("(Nenhum curso cadastrado)");
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("[" + i + "] " + lista.get(i).getNome());
        }
    }

    private static void listarTurmas() {
        System.out.println("LISTA DE TURMAS:");
        var lista = DadosRepository.getInstancia().getTurmas();
        if (lista.isEmpty()) System.out.println("(Nenhuma turma cadastrada)");
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("[" + i + "] Turma: " + lista.get(i).getCodigo());
        }
    }
}