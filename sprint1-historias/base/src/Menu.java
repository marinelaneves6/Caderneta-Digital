import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.reflect.Modifier;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;

/**
 * Menu principal. As opções são as classes compiladas na pasta de módulos que
 * implementam Pagina: para acrescentar uma página basta criar a classe, sem
 * alterar o Main nem este menu.
 */
public final class Menu {
    private final List<Pagina> paginas;

    public Menu() {
        this(pastaDeModulos());
    }

    public Menu(Path pasta) {
        this(Menu.descobrir(pasta));
    }

    private Menu(List<Pagina> paginas) {
        this.paginas = List.copyOf(paginas);
    }

    /** Pasta onde estão compiladas as páginas (a mesma de Main.class). */
    public static Path pastaDeModulos() {
        try {
            URL local = Menu.class.getProtectionDomain().getCodeSource().getLocation();
            return Path.of(local.toURI());
        } catch (URISyntaxException | RuntimeException e) {
            return Path.of("modulos");
        }
    }

    /** Instancia as classes da pasta que implementam Pagina, por ordem de título. */
    public static List<Pagina> descobrir(Path pasta) {
        if (!Files.isDirectory(pasta)) return List.of();
        List<String> nomes;
        try (Stream<Path> ficheiros = Files.list(pasta)) {
            nomes = ficheiros
                    .map(f -> f.getFileName().toString())
                    .filter(n -> n.endsWith(".class") && !n.contains("$"))
                    .map(n -> n.substring(0, n.length() - ".class".length()))
                    .sorted()
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException("Não foi possível ler a pasta de módulos " + pasta, e);
        }
        List<Pagina> paginas = new ArrayList<>();
        try (URLClassLoader carregador = new URLClassLoader(new URL[]{pasta.toUri().toURL()}, Menu.class.getClassLoader())) {
            for (String nome : nomes) {
                try {
                    Class<?> c = Class.forName(nome, false, carregador);
                    boolean pagina = Pagina.class.isAssignableFrom(c) && c != Pagina.class
                            && !c.isInterface() && !Modifier.isAbstract(c.getModifiers());
                    if (pagina) paginas.add((Pagina) c.getDeclaredConstructor().newInstance());
                } catch (ReflectiveOperationException | LinkageError | RuntimeException e) {
                    System.err.println("Aviso: " + nome + " não foi carregado como página (" + e + ").");
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Não foi possível abrir a pasta de módulos " + pasta, e);
        }
        paginas.sort(Comparator.comparing(Pagina::titulo, String.CASE_INSENSITIVE_ORDER));
        return paginas;
    }

    /** Mostra o menu até o utilizador escolher sair (0) ou o teclado terminar. */
    public void abrir(Scanner entrada) {
        while (true) {
            System.out.println();
            System.out.println("=== Caderneta Digital do Coordenador de Turno ===");
            for (int i = 0; i < paginas.size(); i++) {
                System.out.println(" " + (i + 1) + " - " + paginas.get(i).titulo());
            }
            if (paginas.isEmpty()) System.out.println(" (sem módulos instalados)");
            System.out.println(" 0 - Sair");
            System.out.print("Opção: ");
            if (!entrada.hasNextLine()) {
                System.out.println();
                return;
            }
            String opcao = entrada.nextLine().trim();
            if (opcao.equals("0")) return;
            int numero;
            try {
                numero = Integer.parseInt(opcao);
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida. Escolha um número do menu (0 para sair).");
                continue;
            }
            if (numero < 1 || numero > paginas.size()) {
                System.out.println("Opção inválida. Escolha um número do menu (0 para sair).");
                continue;
            }
            try {
                paginas.get(numero - 1).abrir(entrada);
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }
}
