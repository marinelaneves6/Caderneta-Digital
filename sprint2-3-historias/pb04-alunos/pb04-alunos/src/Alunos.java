import java.util.*;
import java.util.function.Predicate;

/** PB04: registar e consultar alunos por turma (gravados em dados/alunos.csv). */
public class Alunos {
    public record Aluno(int numero, String nome, String turma) {}

    private final Csv csv;
    private final Predicate<String> turmaExiste;
    private final Map<Integer, Aluno> lista = new TreeMap<>();

    public Alunos(Csv csv, Predicate<String> turmaExiste) {
        this.csv = csv;
        this.turmaExiste = turmaExiste;
        for (String[] c : csv.ler()) {
            int n = Integer.parseInt(c[0]);
            lista.put(n, new Aluno(n, c[1], c[2]));
        }
    }

    public Aluno registar(String numero, String nome, String turma) {
        Aluno a = validar(numero, nome, turma);
        Validacoes.exigir(!lista.containsKey(a.numero()), "Já existe um aluno com o número " + a.numero() + ".");
        lista.put(a.numero(), a);
        guardar();
        return a;
    }

    public Aluno editar(String numero, String nome, String turma) {
        Aluno a = validar(numero, nome, turma);
        Validacoes.exigir(lista.containsKey(a.numero()), "O aluno " + a.numero() + " não existe.");
        lista.put(a.numero(), a);
        guardar();
        return a;
    }

    private Aluno validar(String numero, String nome, String turma) {
        int n = Validacoes.positivo(numero, "Número");
        String nm = Validacoes.texto(nome, "Nome", 2, 100);
        String t = Validacoes.obrigatorio(turma, "Turma");
        Validacoes.exigir(turmaExiste.test(t), "A turma " + t + " não existe. Registe-a primeiro.");
        return new Aluno(n, nm, t);
    }

    public Optional<Aluno> obter(int numero) { return Optional.ofNullable(lista.get(numero)); }

    public List<Aluno> todos() { return List.copyOf(lista.values()); }

    public List<Aluno> daTurma(String turma) {
        return lista.values().stream().filter(a -> a.turma().equalsIgnoreCase(turma.trim())).toList();
    }

    /** Procura no número, no nome e na turma; texto vazio devolve todos. */
    public List<Aluno> pesquisar(String texto) {
        String t = texto == null ? "" : texto.toLowerCase().trim();
        return lista.values().stream().filter(a -> String.valueOf(a.numero()).contains(t)
            || a.nome().toLowerCase().contains(t) || a.turma().toLowerCase().contains(t)).toList();
    }

    private void guardar() {
        List<String[]> linhas = new ArrayList<>();
        for (Aluno a : lista.values()) linhas.add(new String[]{String.valueOf(a.numero()), a.nome(), a.turma()});
        csv.guardar(linhas);
    }
}
