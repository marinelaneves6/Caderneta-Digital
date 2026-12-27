import java.util.*;

/** PB03: turnos, cursos, classes e turmas. */
public class Escola implements java.io.Serializable {
    public static final List<String> TIPOS = List.of("turno", "curso", "classe");
    public record Turma(String nome, String turno, String curso, String classe) implements java.io.Serializable {}

    public final Map<String, List<String>> listas = new HashMap<>();
    public final List<Turma> turmas = new ArrayList<>();

    public Escola() { TIPOS.forEach(t -> listas.put(t, new ArrayList<>())); }

    /** antigo vazio = criar; caso contrário = mudar o nome (e actualizar as turmas). */
    public void guardarItem(String tipo, String antigo, String nome) {
        List<String> lista = listas.get(tipo);
        exigir(lista != null, "Tipo inválido.");
        exigir(!nome.isBlank() && !lista.contains(nome), "Escreva um nome que ainda não exista.");
        if (antigo.isEmpty()) { lista.add(nome); return; }
        exigir(lista.contains(antigo), "O item a editar não existe.");
        lista.set(lista.indexOf(antigo), nome);
        turmas.replaceAll(t -> new Turma(t.nome(),
            tipo.equals("turno") && t.turno().equals(antigo) ? nome : t.turno(),
            tipo.equals("curso") && t.curso().equals(antigo) ? nome : t.curso(),
            tipo.equals("classe") && t.classe().equals(antigo) ? nome : t.classe()));
    }

    /** indice -1 = criar; caso contrário = editar. */
    public void guardarTurma(int indice, Turma t) {
        exigir(!t.nome().isBlank(), "Escreva o nome da turma.");
        exigir(listas.get("turno").contains(t.turno()) && listas.get("curso").contains(t.curso())
               && listas.get("classe").contains(t.classe()), "Crie e escolha turno, curso e classe.");
        for (int i = 0; i < turmas.size(); i++)
            exigir(i == indice || !turmas.get(i).nome().equals(t.nome()), "Já existe uma turma com esse nome.");
        if (indice < 0) turmas.add(t); else turmas.set(indice, t);
    }

    private static void exigir(boolean ok, String mensagem) {
        if (!ok) throw new IllegalArgumentException(mensagem);
    }
}
