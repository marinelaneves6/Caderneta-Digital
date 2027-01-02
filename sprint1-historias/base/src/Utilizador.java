/** Dados de um utilizador: nome, palavra-passe cifrada e perfil. */
public record Utilizador(String nome, String senha, String perfil) implements java.io.Serializable {}
