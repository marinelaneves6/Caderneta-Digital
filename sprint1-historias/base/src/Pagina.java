import java.util.Scanner;

/**
 * Página (ecrã) de um módulo. Cada história cria uma classe que implementa esta
 * interface e a página aparece sozinha no menu, sem alterar o Main.
 */
public interface Pagina {
    /** Título que aparece no menu. */
    String titulo();

    /** Mostra a página; a interacção é lida do Scanner indicado. */
    void abrir(Scanner entrada);
}
