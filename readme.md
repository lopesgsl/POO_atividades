# Atividade 07 — Programação Orientada a Objetos (POO)
## Tratamento de Exceções em Java

Este repositório contém a resolução completa da **Atividade 07**, abordando os fundamentos do **Tratamento de Exceções em Java**, com respostas detalhadas para as questões teóricas (Questões 1, 2 e 3) e implementação prática documentada das Questões 4, 5 e 6.

---

## Questões Teóricas

### 1. Hierarquia das Exceções em Java: `Throwable`, `Exception`, `RuntimeException` e `Error`

Em Java, todos os eventos excepcionais e erros que ocorrem durante a execução de um programa são representados por objetos organizados em uma hierarquia de classes derivada de `java.lang.Object`.

```text
                        java.lang.Object
                               │
                               ▼
                      java.lang.Throwable
                      ┌────────┴────────┐
                      ▼                 ▼
               java.lang.Error   java.lang.Exception
               (Unchecked)       ┌──────┴──────────────────────┐
               • OutOfMemoryError│                             ▼
               • StackOverflowError│                  java.lang.RuntimeException
               • LinkageError    │                    (Unchecked)
                                 ▼                    • NullPointerException
                        Checked Exceptions            • ArrayIndexOutOfBoundsException
                        • IOException                 • ArithmeticException
                        • SQLException                • IllegalArgumentException
                        • ClassNotFoundException      • NumberFormatException
```

Somente classes que herdam direta ou indiretamente de `Throwable` podem ser lançadas com a palavra-chave `throw` ou capturadas em um bloco `catch`.

#### Diferença entre `Throwable`, `Exception`, `RuntimeException` e `Error`

* **`Throwable` (`java.lang.Throwable`)**
  * É a **superclasse raiz** de todos os erros e exceções da linguagem Java.
  * Define o comportamento comum de toda a árvore, como armazenar a mensagem de erro (`getMessage()`), a causa original encadeada (`getCause()`), o rastreamento de pilha (`printStackTrace()`, `getStackTrace()`) e exceções suprimidas (`getSuppressed()`).
  * **Uso na prática:** Não deve ser capturada diretamente (`catch (Throwable t)`) em códigos comuns de aplicação, pois capturaria tanto exceções tratáveis quanto erros críticos da JVM.

* **`Error` (`java.lang.Error`)**
  * Representa **problemas graves e geralmente irrecuperáveis** ligados ao ambiente de execução (JVM) ou recursos de sistema, fora do controle normal da aplicação.
  * É **não verificada (*unchecked*)**: o compilador não exige `try-catch` nem declaração com `throws`.
  * **Exemplos:** `OutOfMemoryError` (falta de memória heap), `StackOverflowError` (estouro da pilha de chamadas), `NoClassDefFoundError`.
  * **Conduta:** Aplicações comuns **não devem** tentar capturar `Error`, pois a JVM pode já estar em um estado instável para continuar executando.

* **`Exception` (`java.lang.Exception`)**
  * Representa **condições excepcionais recuperáveis** que uma aplicação bem construída pode prever, capturar e tratar adequadamente.
  * Todas as subclasses de `Exception` que **não** herdam de `RuntimeException` são classificadas como **Checked Exceptions (exceções verificadas)**.
  * **Obrigatoriedade:** O compilador exige que exceções verificadas sejam **tratadas** com `try-catch` ou **propagadas** explicitamente na assinatura do método via `throws`.
  * **Exemplos:** `IOException`, `FileNotFoundException`, `SQLException`, `ParseException`, além de exceções de regra de negócio criadas pelo programador (como `IdadeInvalidaException`).

* **`RuntimeException` (`java.lang.RuntimeException`)**
  * É uma subclasse de `Exception` que representa as **Unchecked Exceptions (exceções não verificadas)** em tempo de execução.
  * O compilador **não obriga** o desenvolvedor a capturá-las com `try-catch` nem a declará-las com `throws`.
  * Em geral, decorrem de **falhas de lógica de programação, uso incorreto de APIs ou dados não validados** que poderiam ser evitados com verificações prévias.
  * **Exemplos:** `NullPointerException`, `ArrayIndexOutOfBoundsException`, `ArithmeticException`, `IllegalArgumentException`, `NumberFormatException`.

#### Quadro Comparativo

| Classe | Superclasse Direta | Verificação (Compilador) | Natureza Típica | Deve ser tratada pela aplicação? |
| :--- | :--- | :--- | :--- | :--- |
| **`Throwable`** | `Object` | Depende da subclasse | Raiz de erros e exceções | Não capturar diretamente |
| **`Error`** | `Throwable` | *Unchecked* (não verificada) | Falha grave de JVM / sistema | **Não** (geralmente irrecuperável) |
| **`Exception`** *(exceto `RuntimeException`)* | `Throwable` | *Checked* (verificada) | Falhas externas/previsíveis ou regras de domínio | **Sim** (`try-catch` ou `throws`) |
| **`RuntimeException`** | `Exception` | *Unchecked* (não verificada) | Erro de programação / argumento inválido | Corrigir a lógica ou tratar em pontos de fronteira |

---

### 2. O Bloco `try-with-resources`, Quando Usar e Interfaces Compatíveis

#### O que é o `try-with-resources`?

Introduzido no **Java 7** (e aprimorado no **Java 9** para aceitar variáveis *effectively final* declaradas antes do bloco), o `try-with-resources` é uma construção da linguagem que permite declarar um ou mais **recursos** entre parênteses na instrução `try`:

```java
try (BufferedReader reader = new BufferedReader(new FileReader("dados.txt"))) {
    System.out.println(reader.readLine());
} catch (IOException e) {
    System.err.println("Erro ao ler o arquivo: " + e.getMessage());
}
```

Seu funcionamento garante que **todos os recursos declarados serão fechados automaticamente** via invocação do método `close()` ao término do bloco `try` — tanto em caso de execução normal quanto quando uma exceção é lançada. Quando múltiplos recursos são declarados no mesmo `try (...)`, o fechamento ocorre na **ordem inversa à de declaração** (LIFO).

Além de eliminar o código repetitivo e propenso a falhas dos blocos `finally` tradicionais, o `try-with-resources` resolve um problema clássico: se uma exceção ocorrer dentro do bloco `try` **e** outra ocorrer durante o fechamento automático (`close()`), **a exceção original é preservada e propagada**, enquanto a exceção do `close()` é anexada como **exceção suprimida** (acessível por `Throwable.getSuppressed()`), sem mascarar a falha principal.

#### Quando ele deve ser usado?

Deve ser utilizado **sempre que o programa manipular recursos que precisam ser liberados após o uso** para evitar vazamento de recursos (*resource leaks*), esgotamento de descritores de arquivo ou travamento de conexões:

* Leitura e escrita de arquivos e fluxos de I/O (`FileInputStream`, `FileOutputStream`, `BufferedReader`, `BufferedWriter`, `PrintWriter`);
* Conexões, instruções e conjuntos de resultados JDBC em bancos de dados (`Connection`, `PreparedStatement`, `ResultSet`);
* Comunicação via rede (`Socket`, `ServerSocket`);
* Leitores baseados em streams que precisem ser fechados ao final do escopo (`Scanner` sobre arquivos ou ao final do `main`).

#### Quais interfaces são compatíveis com esse recurso?

Para que um objeto possa ser declarado dentro de um bloco `try-with-resources`, sua classe deve implementar direta ou indiretamente uma das seguintes interfaces:

1. **`java.lang.AutoCloseable`** *(introduzida no Java 7)*:
   * É a interface raiz exigida pelo compilador para o `try-with-resources`.
   * Define o contrato `void close() throws Exception;`.
   * Qualquer classe customizada criada pelo desenvolvedor que implemente `AutoCloseable` torna-se compatível com `try-with-resources`.
2. **`java.io.Closeable`** *(presente desde o Java 5, estende `AutoCloseable` desde o Java 7)*:
   * É uma subinterface especializada para fluxos de entrada e saída (I/O).
   * Define o método `void close() throws IOException;`, restringindo a exceção lançada para `IOException` (ou subtipo) e exigindo que a operação de fechamento seja **idempotente** (chamar `close()` múltiplas vezes não deve causar efeitos colaterais).

---

### 3. O Recurso `multi-catch` (Java 7) e o Principal Cuidado ao Utilizá-lo

#### O que é o `multi-catch`?

Introduzido no **Java 7**, o `multi-catch` permite capturar **dois ou mais tipos diferentes de exceções em um único bloco `catch`**, separando-os pelo operador barra vertical `|` (*pipe*):

```java
try {
    // Código que pode lançar IOException ou SQLException
} catch (IOException | SQLException e) {
    System.err.println("Falha na operação de I/O ou banco de dados: " + e.getMessage());
}
```

Esse recurso existe para **eliminar duplicação de código** quando exceções distintas compartilham exatamente a mesma lógica de tratamento, tornando o código mais enxuto e legível. Como detalhe técnico, a variável de exceção (`e`) em um `multi-catch` é **implicitamente `final`**, não podendo ser reatribuída dentro do bloco `catch`.

#### Qual é o principal cuidado ao utilizá-lo?

O **principal cuidado** exigido pela linguagem é **não combinar exceções que possuam relação de herança (subclasse e superclasse) no mesmo bloco `multi-catch`**.

Por exemplo, o trecho abaixo resulta em **erro de compilação**:

```java
// ERRO DE COMPILAÇÃO: FileNotFoundException já é subclasse de IOException
catch (FileNotFoundException | IOException e) { ... }
```

Como `FileNotFoundException` herda de `IOException`, ela já é naturalmente capturada por `IOException`, tornando a união redundante e proibida pelo compilador Java.

Além da restrição sintática de herança, do ponto de vista de **boas práticas**, deve-se evitar agrupar no mesmo `multi-catch` exceções que exijam tratamentos ou recuperações distintas apenas para reduzir linhas de código — caso contrário, perde-se clareza sobre a causa específica da falha e a capacidade de reagir adequadamente a cada tipo de erro.

---

## Questões Práticas (Implementação)

O código-fonte correspondente às questões práticas está organizado no diretório `Atividade_07`:

### Questão 4 — Consulta de Array com Tratamento de Índice Inválido (`questao_04`)
* **Classe:** [ConsultaArray.java](Atividade_07/questao_04/ConsultaArray.java)
* **Funcionamento:**
  * Lê 5 números inteiros informados pelo usuário e os armazena em um array `int[5]`, validando entradas não numéricas (`NumberFormatException`).
  * Permite ao usuário consultar repetidamente qualquer índice do array até digitar `sair`.
  * Acessa `numeros[indice]` dentro de um bloco `try` e captura `ArrayIndexOutOfBoundsException` para informar amigavelmente quando o índice estiver fora do intervalo permitido (`0` a `4`), além de capturar `NumberFormatException` caso o índice digitado não seja um número inteiro.

### Questão 5 — Exceção Customizada `IdadeInvalidaException` (`questao_05`)
* **Classes:** [IdadeInvalidaException.java](Atividade_07/questao_05/IdadeInvalidaException.java) e [Pessoa.java](Atividade_07/questao_05/Pessoa.java)
* **Funcionamento:**
  * `IdadeInvalidaException` estende `Exception` (exceção verificada / *checked*) com construtores para mensagem, idade informada e causa.
  * A classe `Pessoa` recebe a idade no construtor e no método `setIdade(int idade)`, lançando `IdadeInvalidaException` sempre que `idade < 0 || idade > 150`.
  * Demonstra cenários válidos nos limites (`0`, `25`, `150`) e cenários inválidos (`-5`, `151`, `200`).

### Questão 6 — Relançamento de Exceção Preservando a Causa (`questao_06`)
* **Classes:** [FalhaProcessamentoException.java](Atividade_07/questao_06/FalhaProcessamentoException.java) e [EncadeamentoExcecoes.java](Atividade_07/questao_06/EncadeamentoExcecoes.java)
* **Funcionamento:**
  * Um método de baixo nível tenta converter uma string inválida (`"42abc"`) com `Integer.parseInt(...)`, disparando `NumberFormatException`.
  * A camada intermediária (`processarConfiguracao`) captura `NumberFormatException` e **relança** uma nova `FalhaProcessamentoException`, passando a exceção original como segundo argumento (`causa`) do construtor (`super(mensagem, causa)`).
  * O método chamador captura `FalhaProcessamentoException` e acessa a exceção original por meio de **`e.getCause()`**, exibindo sua classe, mensagem e o *stack trace* completo com `"Caused by"`.

---

## Como Compilar e Executar

Dentro do diretório raiz do projeto, execute os comandos abaixo no terminal:

```bash
# Compilar todas as classes com codificação UTF-8
javac -encoding UTF-8 Atividade_07/questao_04/*.java Atividade_07/questao_05/*.java Atividade_07/questao_06/*.java Atividade_07/Main.java

# Executar a classe principal que demonstra todas as questões (Q4, Q5 e Q6)
java "-Dfile.encoding=UTF-8" -cp Atividade_07 Main
```

Também é possível executar cada questão individualmente:

```bash
java "-Dfile.encoding=UTF-8" -cp Atividade_07 questao_04.ConsultaArray
java "-Dfile.encoding=UTF-8" -cp Atividade_07 questao_05.Pessoa
java "-Dfile.encoding=UTF-8" -cp Atividade_07 questao_06.EncadeamentoExcecoes
```
