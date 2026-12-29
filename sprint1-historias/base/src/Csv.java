import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Gravação em CSV por história: cada história cria um Csv com o nome do seu
 * ficheiro (pasta dados/) e o cabeçalho das colunas. Os campos com vírgulas,
 * aspas ou mudanças de linha são escritos entre aspas duplas (formato RFC 4180).
 */
public final class Csv {
    private final Path ficheiro;
    private final String[] cabecalho;

    /** CSV de uma história, guardado em dados/<nome>.csv. */
    public Csv(String nome, String... cabecalho) {
        this(Path.of("dados", nome + ".csv"), cabecalho);
    }

    /** CSV num ficheiro indicado (usado nos testes com pastas temporárias). */
    public Csv(Path ficheiro, String... cabecalho) {
        Validacoes.exigir(cabecalho != null && cabecalho.length > 0, "O CSV tem de ter um cabeçalho.");
        this.ficheiro = ficheiro;
        this.cabecalho = cabecalho.clone();
    }

    public Path ficheiro() {
        return ficheiro;
    }

    /** Linhas de dados do ficheiro (sem o cabeçalho). Se o ficheiro não existir devolve lista vazia. */
    public List<String[]> ler() {
        if (!Files.exists(ficheiro)) return new ArrayList<>();
        List<String[]> linhas;
        try {
            linhas = dividir(Files.readString(ficheiro, StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new UncheckedIOException("Não foi possível ler " + ficheiro, e);
        }
        if (linhas.isEmpty()) return new ArrayList<>();
        Validacoes.exigir(Arrays.equals(linhas.get(0), cabecalho),
                "O cabeçalho do CSV " + ficheiro.getFileName() + " não corresponde ao esperado.");
        List<String[]> dados = new ArrayList<>(linhas.subList(1, linhas.size()));
        for (String[] linha : dados) verificaLinha(linha.length);
        return dados;
    }

    /** Substitui o conteúdo do ficheiro pelo cabeçalho e pelas linhas indicadas. */
    public void guardar(List<String[]> linhas) {
        StringBuilder sb = new StringBuilder();
        sb.append(linha(cabecalho)).append('\n');
        for (String[] l : linhas) {
            verificaLinha(l.length);
            sb.append(linha(l)).append('\n');
        }
        try {
            Path pasta = ficheiro.getParent();
            if (pasta != null) Files.createDirectories(pasta);
            Files.writeString(ficheiro, sb.toString(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException("Não foi possível gravar " + ficheiro, e);
        }
    }

    /** Acrescenta uma linha de dados ao fim do ficheiro (cria o ficheiro se ainda não existir). */
    public void acrescentar(String... registo) {
        verificaLinha(registo.length);
        List<String[]> linhas = ler();
        linhas.add(registo);
        guardar(linhas);
    }

    /** Texto de uma linha CSV, com os campos já escapados. */
    public static String linha(String... campos) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < campos.length; i++) {
            if (i > 0) sb.append(',');
            sb.append(escapar(campos[i]));
        }
        return sb.toString();
    }

    /** Põe aspas duplas à volta do campo quando contém vírgula, aspas ou mudança de linha. */
    public static String escapar(String campo) {
        String v = campo == null ? "" : campo;
        if (v.contains(",") || v.contains("\"") || v.contains("\n") || v.contains("\r")) {
            return "\"" + v.replace("\"", "\"\"") + "\"";
        }
        return v;
    }

    /** Separa o texto de um ficheiro CSV em linhas e campos. */
    public static List<String[]> dividir(String conteudo) {
        List<String[]> linhas = new ArrayList<>();
        List<String> campos = new ArrayList<>();
        StringBuilder campo = new StringBuilder();
        boolean entreAspas = false;
        boolean linhaComecou = false;
        for (int i = 0; i < conteudo.length(); i++) {
            char c = conteudo.charAt(i);
            if (entreAspas) {
                if (c == '"') {
                    if (i + 1 < conteudo.length() && conteudo.charAt(i + 1) == '"') {
                        campo.append('"');
                        i++;
                    } else {
                        entreAspas = false;
                    }
                } else {
                    campo.append(c);
                }
            } else if (c == '"' && campo.length() == 0) {
                entreAspas = true;
                linhaComecou = true;
            } else if (c == ',') {
                campos.add(campo.toString());
                campo.setLength(0);
                linhaComecou = true;
            } else if (c == '\n' || c == '\r') {
                if (c == '\r' && i + 1 < conteudo.length() && conteudo.charAt(i + 1) == '\n') i++;
                if (linhaComecou || campo.length() > 0) {
                    campos.add(campo.toString());
                    linhas.add(campos.toArray(new String[0]));
                }
                campos.clear();
                campo.setLength(0);
                linhaComecou = false;
            } else {
                campo.append(c);
                linhaComecou = true;
            }
        }
        if (linhaComecou || campo.length() > 0) {
            campos.add(campo.toString());
            linhas.add(campos.toArray(new String[0]));
        }
        return linhas;
    }

    private void verificaLinha(int colunas) {
        Validacoes.exigir(colunas == cabecalho.length, "O CSV " + ficheiro.getFileName()
                + " tem " + cabecalho.length + " colunas; o registo tem " + colunas + ".");
    }
}
