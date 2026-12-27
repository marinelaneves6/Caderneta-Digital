public class TestePB03 {
    static int falhas = 0;

    static void verificar(boolean ok, String nome) {
        System.out.println((ok ? "OK    " : "FALHA ") + nome);
        if (!ok) falhas++;
    }

    static boolean rejeita(Runnable r) {
        try { r.run(); return false; } catch (IllegalArgumentException e) { return true; }
    }

    public static void main(String[] args) {
        var e = new Escola();
        var turma = new Escola.Turma("A", "Manhã", "Informática", "10.ª");
        verificar(rejeita(() -> e.guardarTurma(-1, turma)), "turma sem dados base");
        e.guardarItem("turno", "", "Manhã");
        e.guardarItem("curso", "", "Informática");
        e.guardarItem("classe", "", "10.ª");
        e.guardarTurma(-1, turma);
        verificar(e.turmas.size() == 1, "criar turma");
        e.guardarItem("turno", "Manhã", "Tarde");
        verificar(e.turmas.get(0).turno().equals("Tarde"), "editar turno");
        verificar(rejeita(() -> e.guardarTurma(-1, e.turmas.get(0))), "turma repetida");
        System.exit(falhas == 0 ? 0 : 1);
    }
}
