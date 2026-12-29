import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;

/** Validações comuns a todas as histórias. */
public final class Validacoes {
    /** Formato de data usado na aplicação: dd/mm/aaaa. */
    public static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    /** Formato de hora usado na aplicação: HH:mm. */
    public static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm").withResolverStyle(ResolverStyle.STRICT);

    private Validacoes() {}

    /** Lança IllegalArgumentException com a mensagem quando a condição não se verifica. */
    public static void exigir(boolean condicao, String mensagem) {
        if (!condicao) throw new IllegalArgumentException(mensagem);
    }

    /** Texto obrigatório; devolve o valor sem espaços nas pontas. */
    public static String obrigatorio(String valor, String campo) {
        exigir(valor != null && !valor.isBlank(), "Preencha o campo " + campo + ".");
        return valor.trim();
    }

    /** Texto obrigatório com o número de caracteres entre minimo e maximo. */
    public static String texto(String valor, String campo, int minimo, int maximo) {
        String v = obrigatorio(valor, campo);
        exigir(v.length() >= minimo, campo + " deve ter pelo menos " + minimo + " caracteres.");
        exigir(v.length() <= maximo, campo + " não pode ter mais de " + maximo + " caracteres.");
        return v;
    }

    /** Texto opcional; devolve "" quando está vazio. */
    public static String opcional(String valor) {
        return valor == null ? "" : valor.trim();
    }

    /** Valor obrigatório escolhido de uma lista (ex.: tipo, estado, perfil). */
    public static String opcao(String valor, List<String> permitidas, String campo) {
        String v = obrigatorio(valor, campo);
        exigir(permitidas.contains(v), campo + " inválido. Escolha um de: " + String.join(", ", permitidas) + ".");
        return v;
    }

    /** Data no formato dd/mm/aaaa. */
    public static LocalDate data(String valor, String campo) {
        try {
            return LocalDate.parse(obrigatorio(valor, campo), DATA);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(campo + " inválida. Use o formato dd/mm/aaaa.");
        }
    }

    /** Data no formato dd/mm/aaaa que não pode estar no futuro (ex.: data de uma ocorrência). */
    public static LocalDate dataNaoFutura(String valor, String campo) {
        LocalDate d = data(valor, campo);
        exigir(!d.isAfter(LocalDate.now()), campo + " não pode estar no futuro.");
        return d;
    }

    /** Data no formato dd/mm/aaaa que tem de ser hoje ou mais tarde (ex.: prazo, reunião). */
    public static LocalDate dataFutura(String valor, String campo) {
        LocalDate d = data(valor, campo);
        exigir(!d.isBefore(LocalDate.now()), campo + " tem de ser hoje ou mais tarde.");
        return d;
    }

    /** Hora no formato HH:mm. */
    public static LocalTime hora(String valor, String campo) {
        try {
            return LocalTime.parse(obrigatorio(valor, campo), HORA);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(campo + " inválida. Use o formato HH:mm.");
        }
    }

    /** Número inteiro. */
    public static int inteiro(String valor, String campo) {
        try {
            return Integer.parseInt(obrigatorio(valor, campo));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(campo + " inválido. Escreva um número inteiro.");
        }
    }

    /** Número inteiro maior do que zero (ex.: número de aluno ou de processo). */
    public static int positivo(String valor, String campo) {
        int n = inteiro(valor, campo);
        exigir(n > 0, campo + " tem de ser maior do que zero.");
        return n;
    }

    /** Telefone com 9 dígitos. */
    public static String telefone(String valor, String campo) {
        String v = obrigatorio(valor, campo);
        exigir(v.matches("\\d{9}"), campo + " inválido. Escreva 9 dígitos, por exemplo 923456789.");
        return v;
    }

    /** E-mail opcional; se for preenchido tem de ter um formato válido. */
    public static String emailOpcional(String valor, String campo) {
        String v = opcional(valor);
        exigir(v.isEmpty() || v.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+"), campo + " inválido. Exemplo: nome@escola.ao.");
        return v;
    }

    /** Data no formato português (dd/mm/aaaa). */
    public static String texto(LocalDate data) {
        return data.format(DATA);
    }

    /** Hora no formato HH:mm. */
    public static String texto(LocalTime hora) {
        return hora.format(HORA);
    }
}
