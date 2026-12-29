import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Página do módulo de turmas (PB03). Grava em dados/turmas.csv e dados/turmas-itens.csv. */
public class PaginaTurmas implements Pagina {
    private final Csv turmasCsv = new Csv("turmas", "nome", "turno", "curso", "classe");
    private final Csv itensCsv = new Csv("turmas-itens", "tipo", "nome");

    @Override
    public String titulo() {
        return "Turmas";
    }

    @Override
    public void abrir(Scanner entrada) {
        Escola escola = carregar();
        while (true) {
            System.out.println();
            System.out.println("--- Turmas ---");
            listar(escola);
            System.out.println("1 - Nova turma   2 - Novo turno/curso/classe   3 - Editar turma   0 - Voltar");
            System.out.print("Opção: ");
            if (!entrada.hasNextLine()) return;
            String opcao = entrada.nextLine().trim();
            try {
                switch (opcao) {
                    case "0" -> { return; }
                    case "1" -> guardarTurma(escola, -1, entrada);
                    case "2" -> criarItem(escola, entrada);
                    case "3" -> editarTurma(escola, entrada);
                    default -> System.out.println("Opção inválida. Escolha 0, 1, 2 ou 3.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private Escola carregar() {
        Escola escola = new Escola();
        for (String[] linha : itensCsv.ler()) {
            if (escola.listas.containsKey(linha[0])) escola.listas.get(linha[0]).add(linha[1]);
        }
        for (String[] linha : turmasCsv.ler()) {
            escola.turmas.add(new Escola.Turma(linha[0], linha[1], linha[2], linha[3]));
        }
        return escola;
    }

    private void gravarItens(Escola escola) {
        List<String[]> linhas = new ArrayList<>();
        for (String tipo : Escola.TIPOS) {
            for (String nome : escola.listas.get(tipo)) linhas.add(new String[]{tipo, nome});
        }
        itensCsv.guardar(linhas);
    }

    private void gravarTurmas(Escola escola) {
        List<String[]> linhas = new ArrayList<>();
        for (Escola.Turma t : escola.turmas) linhas.add(new String[]{t.nome(), t.turno(), t.curso(), t.classe()});
        turmasCsv.guardar(linhas);
    }

    private void listar(Escola escola) {
        if (escola.turmas.isEmpty()) {
            System.out.println("(sem turmas)");
            return;
        }
        System.out.println("Turma | Turno | Curso | Classe");
        for (Escola.Turma t : escola.turmas) {
            System.out.println(t.nome() + " | " + t.turno() + " | " + t.curso() + " | " + t.classe());
        }
    }

    private void criarItem(Escola escola, Scanner entrada) {
        String tipo = Validacoes.opcao(ler(entrada, "Tipo (turno/curso/classe): "), Escola.TIPOS, "Tipo");
        String nome = Validacoes.obrigatorio(ler(entrada, "Nome: "), "Nome");
        escola.guardarItem(tipo, "", nome);
        gravarItens(escola);
        System.out.println("Item guardado.");
    }

    private void editarTurma(Escola escola, Scanner entrada) {
        if (escola.turmas.isEmpty()) {
            System.out.println("Não há turmas para editar.");
            return;
        }
        int numero = Validacoes.positivo(ler(entrada, "Número da turma a editar: "), "Número da turma");
        Validacoes.exigir(numero <= escola.turmas.size(), "Não existe a turma número " + numero + ".");
        guardarTurma(escola, numero - 1, entrada);
    }

    private void guardarTurma(Escola escola, int indice, Scanner entrada) {
        if (escola.listas.get("turno").isEmpty() || escola.listas.get("curso").isEmpty() || escola.listas.get("classe").isEmpty()) {
            System.out.println("Crie primeiro pelo menos um turno, um curso e uma classe (opção 2).");
            return;
        }
        String nome = Validacoes.obrigatorio(ler(entrada, "Nome da turma: "), "Nome da turma");
        String turno = Validacoes.opcao(ler(entrada, "Turno (" + String.join(", ", escola.listas.get("turno")) + "): "), escola.listas.get("turno"), "Turno");
        String curso = Validacoes.opcao(ler(entrada, "Curso (" + String.join(", ", escola.listas.get("curso")) + "): "), escola.listas.get("curso"), "Curso");
        String classe = Validacoes.opcao(ler(entrada, "Classe (" + String.join(", ", escola.listas.get("classe")) + "): "), escola.listas.get("classe"), "Classe");
        escola.guardarTurma(indice, new Escola.Turma(nome, turno, curso, classe));
        gravarTurmas(escola);
        System.out.println(indice < 0 ? "Turma criada." : "Turma actualizada.");
    }

    private static String ler(Scanner entrada, String pergunta) {
        System.out.print(pergunta);
        return entrada.hasNextLine() ? entrada.nextLine() : "";
    }
}
