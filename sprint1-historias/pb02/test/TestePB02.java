public class TestePB02 {
    static int falhas = 0;

    static void verificar(boolean ok, String nome) {
        System.out.println((ok ? "OK    " : "FALHA ") + nome);
        if (!ok) falhas++;
    }

    static boolean rejeita(Runnable r) {
        try { r.run(); return false; } catch (IllegalArgumentException e) { return true; }
    }

    public static void main(String[] args) {
        var us = new java.util.HashMap<String, Utilizador>();
        Perfis.guardar(us, "admin", "segredo123", "ADMIN");
        Perfis.guardar(us, "ana", "segredo123", "PROFESSOR");
        verificar(!Perfis.podeGerir(us.get("ana")), "professor não gere");
        Perfis.guardar(us, "ana", "", "COORDENADOR");
        verificar(us.get("ana").perfil().equals("COORDENADOR"), "editar perfil");
        verificar(rejeita(() -> Perfis.guardar(us, "admin", "", "PROFESSOR")), "manter um admin");
        verificar(rejeita(() -> Perfis.guardar(us, "rui", "123", "PROFESSOR")), "palavra-passe curta");
        System.exit(falhas == 0 ? 0 : 1);
    }
}
