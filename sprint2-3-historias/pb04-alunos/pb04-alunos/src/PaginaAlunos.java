import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.function.Predicate;

/** Página «Alunos» do menu (PB04). Aparece sozinha no menu, sem alterar o Main. */
public class PaginaAlunos implements Pagina {
    private final Alunos alunos;

    public PaginaAlunos() {
        this(new Alunos(new Csv("alunos", "numero", "nome", "turma"), turmasDoFicheiro(Path.of("dados", "turmas.csv"))));
    }

    public PaginaAlunos(Alunos alunos) { this.alunos = alunos; }

    public String titulo() { return "Alunos"; }

    public void abrir(Scanner entrada) {
        while (true) {
            System.out.println("\n--- Alunos ---\n 1 - Registar aluno\n 2 - Editar aluno\n 3 - Pesquisar\n 4 - Alunos de uma turma\n 0 - Voltar");
            System.out.print("Opção: ");
            if (!entrada.hasNextLine()) return;
            String opcao = entrada.nextLine().trim();
            try {
                switch (opcao) {
                    case "1" -> registar(entrada);
                    case "2" -> editar(entrada);
                    case "3" -> mostrar(alunos.pesquisar(ler(entrada, "Pesquisar por número, nome ou turma")));
                    case "4" -> mostrar(alunos.daTurma(ler(entrada, "Turma")));
                    case "0" -> { return; }
                    default -> System.out.println("Opção inválida. Escolha um número do menu.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private void registar(Scanner entrada) {
        String numero = ler(entrada, "Número");
        String nome = ler(entrada, "Nome");
        String turma = ler(entrada, "Turma");
        Alunos.Aluno a = alunos.registar(numero, nome, turma);
        System.out.println("Aluno registado: " + a.numero() + " - " + a.nome() + " (" + a.turma() + ")");
    }

    private void editar(Scanner entrada) {
        String numero = ler(entrada, "Número do aluno a editar");
        Alunos.Aluno atual = alunos.obter(Validacoes.positivo(numero, "Número"))
            .orElseThrow(() -> new IllegalArgumentException("O aluno " + numero.trim() + " não existe."));
        String nome = ler(entrada, "Novo nome (Enter mantém \"" + atual.nome() + "\")");
        String turma = ler(entrada, "Nova turma (Enter mantém \"" + atual.turma() + "\")");
        Alunos.Aluno a = alunos.editar(numero, nome.isBlank() ? atual.nome() : nome, turma.isBlank() ? atual.turma() : turma);
        System.out.println("Aluno actualizado: " + a.numero() + " - " + a.nome() + " (" + a.turma() + ")");
    }

    private static void mostrar(List<Alunos.Aluno> lista) {
        if (lista.isEmpty()) System.out.println("Nenhum aluno encontrado.");
        for (Alunos.Aluno a : lista) System.out.println(" " + a.numero() + " - " + a.nome() + " (" + a.turma() + ")");
    }

    private static String ler(Scanner entrada, String pergunta) {
        System.out.print(pergunta + ": ");
        return entrada.hasNextLine() ? entrada.nextLine() : "";
    }

    /** A turma existe se o nome estiver em dados/turmas.csv (coluna «nome» ou «turma»; senão, a 1.ª coluna). */
    public static Predicate<String> turmasDoFicheiro(Path ficheiro) {
        return turma -> nomesDasTurmas(ficheiro).stream().anyMatch(n -> n.equalsIgnoreCase(turma.trim()));
    }

    static List<String> nomesDasTurmas(Path ficheiro) {
        if (!Files.exists(ficheiro)) return List.of();
        try {
            List<String[]> linhas = Csv.dividir(Files.readString(ficheiro, StandardCharsets.UTF_8));
            if (linhas.size() < 2) return List.of();
            String[] cabecalho = linhas.get(0);
            int coluna = 0;
            for (int i = 0; i < cabecalho.length; i++)
                if (cabecalho[i].equalsIgnoreCase("nome") || cabecalho[i].equalsIgnoreCase("turma")) { coluna = i; break; }
            List<String> nomes = new ArrayList<>();
            for (int i = 1; i < linhas.size(); i++) if (linhas.get(i).length > coluna) nomes.add(linhas.get(i)[coluna].trim());
            return nomes;
        } catch (IOException e) {
            throw new UncheckedIOException("Não foi possível ler " + ficheiro, e);
        }
    }
}
