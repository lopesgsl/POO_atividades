# Atividade 06 — Programação Orientada a Objetos (POO)
## Java Collections Framework e Streams API

Este repositório contém a resolução completa da **Atividade 06**, cobrindo os conceitos fundamentais do **Java Collections Framework (JCF)** e da **Streams API**, com respostas para as questões teóricas (Questões 1, 2 e 3) e implementação prática documentada das Questões 4, 5 e 6.

---

## Questões Teóricas

### 1. Java Collections Framework vs. Arrays Tradicionais

**O que é o Java Collections Framework (JCF)?**
O Java Collections Framework é uma arquitetura unificada introduzida a partir do Java 2 (JDK 1.2) que define um conjunto coeso de interfaces, implementações concretas e algoritmos utilitários para armazenar, organizar e manipular grupos de objetos na memória de forma padronizada, segura e eficiente. 

O JCF é estruturado em três pilares principais:
1. **Interfaces:** Contratos abstratos que representam os diferentes tipos de coleções (`Collection`, `List`, `Set`, `Queue`, `Deque` e a árvore paralela `Map`).
2. **Implementações Concretas:** Estruturas de dados prontas para uso e de alta performance (`ArrayList`, `LinkedList`, `HashSet`, `TreeSet`, `HashMap`, `TreeMap`, `ArrayDeque`, etc.).
3. **Algoritmos Polimórficos e Utilitários:** Métodos estáticos reutilizáveis para ordenação (`sort`), busca binária (`binarySearch`), inversão (`reverse`), embaralhamento (`shuffle`), além da integração com a API de **Streams** e **Generics**.

**Principais benefícios em relação ao uso de arrays tradicionais (`Tipo[]`):**

* **Redimensionamento Dinâmico (Tamanho Flexível):**
  * *Arrays:* Possuem tamanho fixo estabelecido no momento da sua instanciação. Para aumentar a capacidade, o desenvolvedor precisa manualmente criar um novo array maior e copiar cada elemento (`System.arraycopy`).
  * *Collections:* Coleções como `ArrayList` gerenciam seu tamanho automaticamente, redimensionando e realocando espaço sob demanda conforme novos elementos são adicionados.
* **Diversidade de Estruturas de Dados Abstratas:**
  * *Arrays:* Oferecem exclusivamente armazenamento sequencial contíguo indexado por inteiros.
  * *Collections:* Disponibilizam estruturas especializadas para cada necessidade de acesso algorítmico, como tabelas hash (`HashSet`/`HashMap`), listas ligadas (`LinkedList`), árvores binárias de busca balanceadas (`TreeSet`/`TreeMap`) e pilhas/filas de dois extremos (`ArrayDeque`), permitindo escolher a estrutura com a melhor complexidade temporal ($O(1)$, $O(\log n)$).
* **Algoritmos e Operações de Alto Nível Embutidos:**
  * O JCF já fornece métodos prontos e testados para verificar existência (`contains`), verificar intersecção (`retainAll`), remover condicionalmente (`removeIf`), ordenar (`sort`) e transformar dados em fluxos (`stream()`), dispensando a escrita repetitiva de laços `for/while`.
* **Segurança de Tipos em Tempo de Compilação com Generics:**
  * *Arrays:* São covariantes (`String[]` é tratado como subtipo de `Object[]`), o que pode acarretar exceções em tempo de execução (`ArrayStoreException`).
  * *Collections:* Utilizam Generics invariantes (`List<String>`), garantindo validação estrita de tipos em tempo de compilação e eliminando a necessidade de *casts* manuais ou riscos de `ClassCastException`.
* **Interoperabilidade e Baixo Acoplamento:**
  * Ao programar orientado às interfaces do JCF (`List<T>`, `Set<T>`, `Map<K, V>`), o código cliente pode alterar a implementação subjacente (ex.: trocar `ArrayList` por `LinkedList`) sem quebrar nenhuma parte do sistema.

---

### 2. Diferenças entre as Interfaces `List`, `Set` e `Map`

As interfaces `List`, `Set` e `Map` representam os três principais paradigmas de armazenamento de dados no Java:

| Característica | `List<E>` | `Set<E>` | `Map<K, V>` |
| :--- | :--- | :--- | :--- |
| **Hierarquia** | Herda de `Collection<E>` | Herda de `Collection<E>` | Não herda de `Collection` (árvore própria) |
| **Duplicidade** | **Permite** elementos duplicados | **Não permite** elementos duplicados | **Chaves únicas**; Valores podem se repetir |
| **Ordenação** | **Sempre ordenada por índice** (preserva ordem de inserção) | Depende da classe (`HashSet` não ordenado, `TreeSet` ordenado) | Depende da classe (`HashMap` não ordenado, `TreeMap` ordenado por chave) |
| **Forma de Acesso** | Posicional por índice inteiro: `get(int index)` | Verificação de pertinência: `contains(Object o)` ou iteração | Por chave única: `get(Object key)` |
| **Identificação de Igualdade** | `equals()` | `equals()` e `hashCode()` (ou `compareTo`) | `equals()` e `hashCode()` na chave (`Key`) |

#### Exemplos Práticos de Utilização:

* **Quando utilizar `List`:**
  * **Carrinho de Compras de um E-commerce:** O cliente pode adicionar múltiplas unidades do mesmo produto (duplicatas permitidas) e a ordem em que foram adicionados importa.
  * **Feed de Postagens ou Histórico Cronológico:** Onde os registros precisam manter a sequência temporal exata de chegada e podem ser acessados por paginação indexada.
* **Quando utilizar `Set`:**
  * **Cadastro de CPFs / E-mails de Usuários:** Onde não pode haver duas pessoas registradas com o mesmo identificador único.
  * **Tags de um Artigo de Blog:** Um conjunto de rótulos únicos (ex.: `{"java", "backend", "poo"}`), onde adicionar uma tag já existente não deve gerar redundância.
  * **Permissões de Acesso de um Usuário (Roles):** Conjunto de papéis (`ADMIN`, `USER`, `MODERATOR`), em que a existência do papel define a autorização.
* **Quando utilizar `Map`:**
  * **Tabela de Sessões Web / Cache em Memória:** Mapear `tokenDeSessao -> ObjetoUsuario` para consulta instantânea em $O(1)$.
  * **Catálogo de Produtos por Código de Barras:** Mapear `codigoDeBarras -> Produto`.
  * **Contador de Frequência de Palavras:** Mapear `palavra -> quantidadeDeOcorrencias`.

---

### 3. Comparativo: `HashSet`, `LinkedHashSet` e `TreeSet`

As três classes são implementações concretas da interface `Set`, mas utilizam estruturas internas diferentes com impactos diretos em ordem, complexidade e memória:

| Critério | `HashSet` | `LinkedHashSet` | `TreeSet` |
| :--- | :--- | :--- | :--- |
| **Estrutura Interna** | Tabela Hash (baseada internamente em `HashMap`) | Tabela Hash + Lista Duplamente Encadeada (baseada em `LinkedHashMap`) | Árvore Binária Balanceada Rubro-Negra (baseada em `TreeMap`) |
| **Ordem dos Elementos** | **Nenhuma garantia de ordem.** A ordem depende dos valores de *hash* e pode mudar durante redimensionamentos. | **Preserva a ordem de inserção** (ou ordem de acesso). | **Elementos sempre ordenados** (ordem natural via `Comparable` ou personalizada via `Comparator`). |
| **Complexidade: Inserção (`add`)** | **$O(1)$** amortizado | **$O(1)$** amortizado | **$O(\log n)$** |
| **Complexidade: Busca (`contains`)** | **$O(1)$** amortizado | **$O(1)$** amortizado | **$O(\log n)$** |
| **Complexidade: Remoção (`remove`)** | **$O(1)$** amortizado | **$O(1)$** amortizado | **$O(\log n)$** |
| **Consumo de Memória** | **Baixo a Moderado.** Aloca a tabela de buckets e os nós de hash padrão. | **Mais elevado.** Além da tabela hash, cada nó guarda dois ponteiros extras (`before` e `after`) para encadear a lista. | **Moderado a Alto.** Cada nó da árvore rubro-negra (`Entry`) mantém ponteiros para pai (`parent`), filhos (`left`, `right`) e a cor do nó. |
| **Suporte a `null`** | Permite 1 elemento `null`. | Permite 1 elemento `null`. | **Não permite `null`** (lança `NullPointerException` ao tentar comparar chaves). |
| **Requisitos dos Objetos** | Sobrescrever corretamente `equals()` e `hashCode()`. | Sobrescrever corretamente `equals()` e `hashCode()`. | Implementar `Comparable<T>` ou fornecer um `Comparator<T>`. |

#### Resumo de Decisão Prática:
* Use **`HashSet`** quando você precisa da máxima velocidade possível ($O(1)$) e a ordem de exibição/iteração dos elementos não importa.
* Use **`LinkedHashSet`** quando você precisa de velocidade $O(1)$, mas precisa garantir que a iteração ocorra na mesma ordem em que os elementos foram inseridos.
* Use **`TreeSet`** quando os elementos precisam estar constantemente ordenados (ordem alfabética, numérica, data, etc.) ou quando são necessárias consultas de intervalo (`headSet`, `tailSet`, `subSet`).

---

## Questões Práticas (Implementação)

O código-fonte correspondente a cada questão prática está localizado no diretório `Atividade_06`:

### Questão 4 — Gerenciador de Usuários (`questao_04`)
* **Classes:** [Usuario.java](file:///c:/Users/cchrr/IdeaProjects/SteamClone/POO_atividades/Atividade_06/questao_04/Usuario.java) e [GerenciadorUsuarios.java](file:///c:/Users/cchrr/IdeaProjects/SteamClone/POO_atividades/Atividade_06/questao_04/GerenciadorUsuarios.java).
* **Coleção Escolhida:** `Map<String, Usuario>` (especificamente `LinkedHashMap<String, Usuario>`), utilizando o e-mail normalizado como chave única.
* **Justificativa:**
  * O e-mail funciona como chave primária natural do usuário.
  * O uso do `Map` garante unicidade imediata de chaves e complexidade **$O(1)$** tanto na inserção, quanto na busca e remoção por e-mail.
  * Evita a desvantagem de um `Set`, onde para buscar ou remover um usuário conhecendo apenas seu e-mail seria necessário iterar todos os elementos em $O(n)$ ou instanciar um objeto fictício (*dummy*).

### Questão 5 — Simulação de Navegador Web com Pilha (`questao_05`)
* **Classe:** [NavegadorWeb.java](file:///c:/Users/cchrr/IdeaProjects/SteamClone/POO_atividades/Atividade_06/questao_05/NavegadorWeb.java).
* **Estrutura Escolhida:** `Deque<String>` implementado por `ArrayDeque<String>`.
* **Justificativa:** A classe legada `java.util.Stack` estende `Vector` e possui sincronização desnecessária, sendo desaconselhada na documentação oficial do Java. O `ArrayDeque` é a estrutura moderna e recomendada para pilhas LIFO (*Last-In, First-Out*), oferecendo operações `push()`, `pop()` e `peek()` em tempo $O(1)$.
* **Comportamento:** Ao visitar uma página, ela é adicionada ao topo da pilha. Ao acionar o método `voltar()`, a página atual é desempilhada, retornando à anterior.

### Questão 6 — Operações com Java Streams (`questao_06`)
* **Classe:** [ProcessadorStreams.java](file:///c:/Users/cchrr/IdeaProjects/SteamClone/POO_atividades/Atividade_06/questao_06/ProcessadorStreams.java).
* **Sub-itens implementados:**
  1. **Remoção de números menores que 0:** `numeros.stream().filter(n -> n >= 0).collect(Collectors.toList())`.
  2. **Filtragem de palavras iniciadas com 'P':** `strings.stream().filter(s -> s.toUpperCase().startsWith("P")).forEach(...)`.
  3. **Palavras únicas de um parágrafo em um Set:** Tokenização do texto com regex `[^\\p{L}\\p{Nd}]+`, filtragem e coleta em um `TreeSet<String>` para exibição das palavras únicas sem repetição e ordenadas.

---

## Como Compilar e Executar

Dentro do diretório raiz do projeto, execute os comandos abaixo no terminal:

```bash
# Compilar todas as classes com codificação UTF-8
javac -encoding UTF-8 Atividade_06/questao_04/*.java Atividade_06/questao_05/*.java Atividade_06/questao_06/*.java Atividade_06/Main.java

# Executar a classe principal que demonstra todas as questões
java "-Dfile.encoding=UTF-8" -cp Atividade_06 Main
```
