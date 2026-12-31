import java.util.Map;

/** PB01: login com palavra-passe. */
public class Autenticacao {
    public static Utilizador autenticar(Map<String, Utilizador> utilizadores, String nome, String senha) {
        Utilizador u = utilizadores.get(nome);
        return u != null && Seguranca.verificar(senha, u.senha()) ? u : null;
    }
}
