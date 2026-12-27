import java.util.*;

/** PB02: gestão de utilizadores e permissões. */
public class Perfis {
    public static final List<String> PERFIS = List.of("ADMIN", "COORDENADOR", "PROFESSOR", "DIRECCAO");

    public static boolean podeGerir(Utilizador u) { return u.perfil().equals("ADMIN"); }

    /** Cria ou edita. Na edição, palavra-passe vazia mantém a anterior. */
    public static void guardar(Map<String, Utilizador> utilizadores, String nome, String senha, String perfil) {
        Utilizador antigo = utilizadores.get(nome);
        exigir(!nome.isBlank(), "Escreva o nome de utilizador.");
        exigir(PERFIS.contains(perfil), "Escolha um perfil da lista.");
        exigir((antigo != null && senha.isEmpty()) || senha.length() >= 8,
               "A palavra-passe deve ter pelo menos 8 caracteres.");
        exigir(antigo == null || !antigo.perfil().equals("ADMIN") || perfil.equals("ADMIN")
               || utilizadores.values().stream().filter(u -> u.perfil().equals("ADMIN")).count() > 1,
               "Tem de existir pelo menos um administrador.");
        String cifrada = senha.isEmpty() ? antigo.senha() : Seguranca.cifrar(senha);
        utilizadores.put(nome, new Utilizador(nome, cifrada, perfil));
    }

    private static void exigir(boolean ok, String mensagem) {
        if (!ok) throw new IllegalArgumentException(mensagem);
    }
}
