import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.Set;

/** Testes da PB04 (alunos por turma). */
public class TestePB04 {
    static int falhas = 0;

    static void verificar(boolean ok, String nome) {
        System.out.println((ok ? "OK    " : "FALHA ") + nome);
        if (!ok) falhas++;
    }

    static boolean rejeita(Runnable r) {
        try { r.run(); return false; } catch (IllegalArgumentException e) { return true; }
    }

    static Alunos novo(Path ficheiro) {
        return new Alunos(new Csv(ficheiro, "numero", "nome", "turma"), t -> Set.of("10A", "10B").contains(t));
    }

    public static void main(String[] args) throws Exception {
        Path pasta = Files.createTempDirectory("caderneta-pb04");
        Alunos a = novo(pasta.resolve("alunos.csv"));
        a.registar("1", "Ana, \"Maria\"", "10A");
        a.registar("2", "Rui", "10B");
        verificar(a.todos().size() == 2, "registar alunos");
        verificar(rejeita(() -> a.registar("1", "Outro", "10A")), "número repetido");
        verificar(rejeita(() -> a.registar("0", "Outro", "10A")), "número zero");
        verificar(rejeita(() -> a.registar("abc", "Outro", "10A")), "número que não é inteiro");
        verificar(rejeita(() -> a.registar("3", " ", "10A")), "nome obrigatório");
        verificar(rejeita(() -> a.registar("3", "Bento", "10Z")), "turma que não existe");
        a.editar("2", "Rui Costa", "10A");
        verificar(a.obter(2).get().nome().equals("Rui Costa") && a.obter(2).get().turma().equals("10A"), "editar aluno");
        verificar(rejeita(() -> a.editar("9", "Ninguém", "10A")), "editar aluno que não existe");
        verificar(a.pesquisar("costa").size() == 1, "pesquisar por nome");
        verificar(a.pesquisar("2").size() == 1, "pesquisar por número");
        verificar(a.pesquisar("").size() == 2, "pesquisa vazia devolve todos");
        verificar(a.daTurma("10A").size() == 2 && a.daTurma("10B").isEmpty(), "alunos de uma turma");
        verificar(novo(pasta.resolve("alunos.csv")).todos().equals(a.todos()), "gravar e ler CSV (vírgulas e aspas)");

        Path turmas = pasta.resolve("turmas.csv");
        verificar(!PaginaAlunos.turmasDoFicheiro(turmas).test("10A"), "sem turmas.csv nenhuma turma existe");
        Files.writeString(turmas, "nome,turno\n10A,Manhã\n\"11B\",Tarde\n", StandardCharsets.UTF_8);
        verificar(PaginaAlunos.turmasDoFicheiro(turmas).test("10A") && PaginaAlunos.turmasDoFicheiro(turmas).test("11b"),
                "turma lida de turmas.csv");
        verificar(!PaginaAlunos.turmasDoFicheiro(turmas).test("12C"), "turma que não está em turmas.csv");

        Alunos b = novo(pasta.resolve("pagina.csv"));
        String texto = executar(new PaginaAlunos(b), "1\n7\nAna Maria\n10A\n1\n0\nSem Número\n10A\n3\nana\n4\n10A\n9\n0\n");
        verificar(texto.contains("Aluno registado: 7 - Ana Maria (10A)"), "página regista aluno");
        verificar(texto.contains("Erro: Número tem de ser maior do que zero."), "página mostra o erro e continua");
        verificar(texto.contains(" 7 - Ana Maria (10A)") && texto.contains("Opção inválida"), "página pesquisa, lista e recusa opção");
        System.out.println(falhas == 0 ? "PB04: tudo OK" : falhas + " falha(s)");
        System.exit(falhas == 0 ? 0 : 1);
    }

    static String executar(Pagina pagina, String entrada) {
        PrintStream original = System.out;
        ByteArrayOutputStream saida = new ByteArrayOutputStream();
        System.setOut(new PrintStream(saida, true, StandardCharsets.UTF_8));
        try { pagina.abrir(new Scanner(entrada)); } finally { System.setOut(original); }
        return saida.toString(StandardCharsets.UTF_8);
    }
}
