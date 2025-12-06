package model;

public interface Autenticavel {
    // Método abstrato (apenas a assinatura)
    boolean autenticar(String login, String senha);
}