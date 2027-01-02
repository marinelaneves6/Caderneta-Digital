# Aplicação Java (consola) — base dos módulos

Protótipo em Java das histórias do projecto, com a **base comum** às histórias seguintes (issue #21 — «Base dos módulos»):

> **Nota sobre o nome da pasta.** Apesar do nome, `sprint1-historias/` reúne o protótipo de consola de **todas** as histórias, de qualquer sprint: já inclui a base dos módulos (issue #21, Sprint 3) e as histórias PB01 a PB03. Cada história nova entra aqui como `pbNN/`, porque `compilar.sh` e `testar.sh` só compilam `*/src/*.java` e `*/test/*.java` dentro desta pasta. A sprint de cada história está no quadro (campo Iteration) e na etiqueta `sprint-N` da issue, não no nome da pasta.

| Ficheiro | Função |
| --- | --- |
| `base/src/Main.java` | Ponto de entrada. Não precisa de alterações para acrescentar páginas. |
| `base/src/Menu.java` | Descobre as páginas compiladas e apresenta o menu. |
| `base/src/Pagina.java` | Interface que cada página (módulo) implementa (`titulo()` e `abrir(Scanner)`). |
| `base/src/Validacoes.java` | Validações comuns: texto obrigatório, opções, datas, horas, números, telefone e e-mail. |
| `base/src/Csv.java` | Gravação em CSV por história, na pasta `dados/` (com aspas para vírgulas, aspas e mudanças de linha). |
| `base/src/Utilizador.java`, `base/src/Seguranca.java` | Classes partilhadas: utilizador (registo) e cifra de palavras-passe («sal:hash»). |
| `base/test/TesteBase.java` | Testes da base (validações, CSV e menu). |

Histórias com página: `pb03/src/PaginaTurmas.java` (Turmas: lista, cria itens de base e turmas, edita e grava em CSV).
As histórias PB01 (`pb01/`: `Autenticacao`), PB02 (`pb02/`: `Perfis`) e PB03 (`pb03/`) mantêm as classes e testes da Sprint 1; as classes comuns (`Utilizador`, `Seguranca`) ficam na base, para não haver cópias repetidas nas pastas das histórias.

## Como compilar e executar

Requer um JDK (testado com o JDK 23). A partir da pasta `sprint1-historias/`:

```bash
./compilar.sh          # compila base e histórias para modulos/
java -cp modulos Main  # abre o menu
```

Sem o script (Git Bash, Linux ou macOS):

```bash
javac -d modulos $(find . -path '*/src/*.java')
java -cp modulos Main
```

Os dados são gravados em `dados/<nome>.csv` (ex.: `dados/turmas.csv`), na pasta onde a aplicação é executada. A pasta `dados/` está no `.gitignore`: nunca devem ser enviados dados pessoais reais para o Git. Se os acentos aparecerem trocados no terminal, use `java -Dstdout.encoding=UTF-8 -cp modulos Main`.

## Como acrescentar uma página nova (história)

1. Criar a pasta da história, por exemplo `pb04/src/`.
2. Criar uma classe que implemente `Pagina` (e as classes do modelo da história):

```java
import java.util.Scanner;

public class PaginaAlunos implements Pagina {
    private final Csv alunosCsv = new Csv("alunos", "numero", "nome", "turma");

    @Override
    public String titulo() {
        return "Alunos";
    }

    @Override
    public void abrir(Scanner entrada) {
        // ler do teclado, validar com Validacoes e ler/gravar com alunosCsv
    }
}
```

3. Compilar (`./compilar.sh`) e abrir a aplicação: a página aparece no menu, por ordem de título, **sem alterar `Main.java` nem `Menu.java`**.
4. Criar os testes em `pb04/test/TestePB04.java` (com `main`, como os testes da Sprint 1).

## Testes

```bash
./testar.sh
```

Compila a base e todas as histórias e corre `TesteBase`, `TestePB02` e `TestePB03` (resultado: 39 verificações aprovadas na base e os testes da Sprint 1 aprovados).
