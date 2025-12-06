# Sistema EduConnect

Aplicação de console para gestão educacional: cadastro de alunos, professores, cursos, turmas, matrículas, notas e relatórios gerais.
Projeto desenvolvido para a disciplina de Programação Orientada a Objetos na faculdade.

## Requisitos
- JDK 17+ (ajuste se usar versão diferente)
- `JAVA_HOME` configurado
- Projeto em estrutura padrão `src/`

## Execução
Compile e execute a classe principal:
```bash
javac -d out -sourcepath src src/ui/SistemaEduConnect.java
java -cp out ui.SistemaEduConnect
```

## Funcionalidades do menu
1. Cadastrar Aluno  
2. Cadastrar Professor  
3. Cadastrar Curso (Presencial ou EAD)  
4. Criar Turma (seleciona professor e curso)  
5. Matricular Aluno em Turma  
6. Registrar Avaliação (Notas)  
7. Gerar Relatórios Gerais  
0. Sair  

## Observações
- O sistema carrega dados fictícios ao iniciar.
- As listas são exibidas com índices para seleção em turmas, alunos, professores e cursos.
