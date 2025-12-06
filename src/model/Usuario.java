package model;

// Agora o Usuario assina dois contratos: Autenticavel e Relatorio
public abstract class Usuario implements Autenticavel, Relatorio {
    protected String nome;
    protected String login;
    protected String senha;

    public Usuario(String nome, String login, String senha) {
        this.nome = nome;
        this.login = login;
        this.senha = senha;
    }

    // Implementação da Interface Autenticavel
    @Override
    public boolean autenticar(String login, String senha) {
        // Verifica se o login E a senha batem com os dados do objeto
        return this.login.equals(login) && this.senha.equals(senha);
    }

    public String getNome() {
        return nome;
    }
    
}