public class TestePB01 {
    static int falhas = 0;

    static void verificar(boolean ok, String nome) {
        System.out.println((ok ? "OK    " : "FALHA ") + nome);
        if (!ok) falhas++;
    }

    static boolean rejeita(Runnable r) {
        try { r.run(); return false; } catch (IllegalArgumentException e) { return true; }
    }

    public static void main(String[] args) {
        String hash = Seguranca.cifrar("segredo123");
        var us = java.util.Map.of("admin", new Utilizador("admin", hash, "ADMIN"));
        verificar(Autenticacao.autenticar(us, "admin", "segredo123") != null, "login correcto");
        verificar(Autenticacao.autenticar(us, "admin", "errada") == null, "palavra-passe errada");
        verificar(Autenticacao.autenticar(us, "x", "segredo123") == null, "utilizador inexistente");
        verificar(!hash.contains("segredo123"), "palavra-passe com hash");
        System.exit(falhas == 0 ? 0 : 1);
    }
}
