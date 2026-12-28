import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;

/** Testes da base dos módulos (validações comuns, CSV por história e menu). */
public class TesteBase {
    static int falhas = 0;

    static void verificar(boolean ok, String nome) {
        System.out.println((ok ? "OK    " : "FALHA ") + nome);
        if (!ok) falhas++;
    }

    static boolean rejeita(Runnable r) {
        try { r.run(); return false; } catch (IllegalArgumentException e) { return true; }
    }

    public static void main(String[] args) throws Exception {
        validacoes();
        csv();
        menu();
        System.out.println(falhas == 0 ? "Base dos módulos: tudo OK" : falhas + " falha(s)");
        System.exit(falhas == 0 ? 0 : 1);
    }

    static void validacoes() {
        verificar(rejeita(() -> Validacoes.exigir(false, "erro")), "exigir recusa condição falsa");
        verificar(Validacoes.obrigatorio("  Ana  ", "Nome").equals("Ana"), "texto obrigatório sem espaços");
        verificar(rejeita(() -> Validacoes.obrigatorio("   ", "Nome")), "texto obrigatório vazio");
        verificar(rejeita(() -> Validacoes.texto("abc", "Descrição", 5, 100)), "texto curto");
        verificar(rejeita(() -> Validacoes.texto("abcdef", "Descrição", 5, 5)), "texto longo");
        verificar(Validacoes.opcao("Pendente", List.of("Pendente", "Cumprida"), "Estado").equals("Pendente"), "opção válida");
        verificar(rejeita(() -> Validacoes.opcao("Outro", List.of("Pendente", "Cumprida"), "Estado")), "opção inválida");
        verificar(Validacoes.data("31/12/2026", "Data").equals(LocalDate.of(2026, 12, 31)), "data válida");
        verificar(rejeita(() -> Validacoes.data("31/02/2026", "Data")), "data impossível");
        verificar(rejeita(() -> Validacoes.data("2026-12-31", "Data")), "data com formato errado");
        verificar(rejeita(() -> Validacoes.dataNaoFutura(Validacoes.texto(LocalDate.now().plusDays(1)), "Data")), "data no futuro");
        verificar(Validacoes.dataNaoFutura(Validacoes.texto(LocalDate.now()), "Data").equals(LocalDate.now()), "data de hoje é aceite");
        verificar(rejeita(() -> Validacoes.dataFutura(Validacoes.texto(LocalDate.now().minusDays(1)), "Data")), "data no passado");
        verificar(Validacoes.hora("09:30", "Hora").equals(LocalTime.of(9, 30)), "hora válida");
        verificar(rejeita(() -> Validacoes.hora("24:00", "Hora")), "hora impossível");
        verificar(Validacoes.inteiro("12", "Número") == 12, "inteiro válido");
        verificar(rejeita(() -> Validacoes.inteiro("doze", "Número")), "inteiro inválido");
        verificar(rejeita(() -> Validacoes.positivo("0", "Número")), "positivo zero");
        verificar(Validacoes.telefone("923456789", "Telefone").equals("923456789"), "telefone válido");
        verificar(rejeita(() -> Validacoes.telefone("92345678", "Telefone")), "telefone curto");
        verificar(Validacoes.emailOpcional("", "E-mail").isEmpty(), "e-mail vazio é aceite");
        verificar(Validacoes.emailOpcional("ana@escola.ao", "E-mail").equals("ana@escola.ao"), "e-mail válido");
        verificar(rejeita(() -> Validacoes.emailOpcional("ana@", "E-mail")), "e-mail inválido");
    }

    static void csv() throws Exception {
        Path pasta = Files.createTempDirectory("caderneta-csv");
        Csv alunos = new Csv(pasta.resolve("alunos.csv"), "numero", "nome", "observacao");
        verificar(alunos.ler().isEmpty(), "CSV inexistente devolve lista vazia");
        List<String[]> linhas = new ArrayList<>();
        linhas.add(new String[]{"1", "Ana, Maria", "diz \"olá\""});
        linhas.add(new String[]{"2", "Rui", "linha 1\nlinha 2"});
        alunos.guardar(linhas);
        List<String[]> lidas = alunos.ler();
        verificar(lidas.size() == 2, "CSV guarda e lê as duas linhas");
        verificar(Arrays.equals(lidas.get(0), linhas.get(0)), "CSV preserva vírgulas e aspas");
        verificar(Arrays.equals(lidas.get(1), linhas.get(1)), "CSV preserva mudança de linha");
        String conteudo = Files.readString(alunos.ficheiro(), StandardCharsets.UTF_8);
        verificar(conteudo.startsWith("numero,nome,observacao\n"), "CSV começa pelo cabeçalho");
        verificar(conteudo.contains("\"Ana, Maria\",\"diz \"\"olá\"\"\""), "CSV escapa campos corretamente");
        alunos.acrescentar("3", "Bento", "");
        verificar(alunos.ler().size() == 3 && alunos.ler().get(2)[1].equals("Bento"), "CSV acrescenta linha");
        verificar(rejeita(() -> alunos.acrescentar("4", "Sem observação")), "CSV recusa linha com colunas a mais ou a menos");
        verificar(new Csv("turmas", "nome", "turno").ficheiro().equals(Path.of("dados", "turmas.csv")),
                "por omissão o CSV fica em dados/<nome>.csv");
    }

    static void menu() throws Exception {
        Path trabalho = Files.createTempDirectory("caderneta-menu");
        Path fontes = Files.createDirectories(trabalho.resolve("fontes"));
        Path classes = trabalho.resolve("classes");
        Files.createDirectories(classes);
        Files.writeString(fontes.resolve("PaginaFalsa.java"),
                "import java.util.Scanner;\n"
                + "public class PaginaFalsa implements Pagina {\n"
                + "    public String titulo() { return \"Página de teste\"; }\n"
                + "    public void abrir(Scanner entrada) { System.out.println(\"PAGINA-TESTE-ABERTA\"); }\n"
                + "}\n");
        Files.writeString(fontes.resolve("Auxiliar.java"), "public class Auxiliar {}\n");
        JavaCompiler compilador = ToolProvider.getSystemJavaCompiler();
        verificar(compilador != null, "compilador Java disponível");
        int codigo = compilador.run(null, null, null, "-cp", System.getProperty("java.class.path"),
                "-d", classes.toString(), fontes.resolve("PaginaFalsa.java").toString(), fontes.resolve("Auxiliar.java").toString());
        verificar(codigo == 0, "página nova compilada sem alterar o Main");
        List<Pagina> paginas = Menu.descobrir(classes);
        verificar(paginas.size() == 1 && paginas.get(0).titulo().equals("Página de teste"),
                "menu descobre a página nova e ignora as outras classes");
        verificar(Menu.descobrir(trabalho.resolve("nao-existe")).isEmpty(), "pasta de módulos inexistente não falha");

        PrintStream original = System.out;
        ByteArrayOutputStream saida = new ByteArrayOutputStream();
        System.setOut(new PrintStream(saida, true, StandardCharsets.UTF_8));
        try {
            new Menu(classes).abrir(new Scanner("9\n1\n0\n"));
        } finally {
            System.setOut(original);
        }
        String texto = saida.toString(StandardCharsets.UTF_8);
        verificar(texto.contains("1 - Página de teste"), "menu mostra a página nova");
        verificar(texto.contains("Opção inválida"), "menu recusa opção inválida");
        verificar(texto.contains("PAGINA-TESTE-ABERTA"), "menu abre a página escolhida");
    }
}
