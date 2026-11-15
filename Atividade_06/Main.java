import questao_04.GerenciadorUsuarios;
import questao_04.Usuario;
import questao_05.NavegadorWeb;
import questao_06.ProcessadorStreams;

import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        // =========================================================================
        // QUESTÃO 4: Sistema de Usuários (Inserção, Listagem e Remoção sem duplicidade de e-mail)
        // =========================================================================
        System.out.println("====================================================================");
        System.out.println("QUESTÃO 04 - SISTEMA DE GERENCIAMENTO DE USUÁRIOS (MAP / UNICIDADE)");
        System.out.println("====================================================================");

        GerenciadorUsuarios gerenciador = new GerenciadorUsuarios();

        // 1. Inserindo usuários
        System.out.println("\n[1] Inserindo usuários iniciais...");
        boolean u1 = gerenciador.inserir(new Usuario("alice@email.com", "Alice Santos", "senha123"));
        boolean u2 = gerenciador.inserir(new Usuario("bob@email.com", "Bob Silva", "segredo456"));
        boolean u3 = gerenciador.inserir(new Usuario("carlos@email.com", "Carlos Souza", "carlos2026"));

        System.out.println("  • Alice inserida: " + u1);
        System.out.println("  • Bob inserido:   " + u2);
        System.out.println("  • Carlos inserido: " + u3);

        // 2. Tentativa de inserção com e-mail duplicado (mesmo com variação de maiúsculas)
        System.out.println("\n[2] Testando validação de e-mail duplicado:");
        Usuario duplicado = new Usuario("ALICE@email.com", "Alice Outra", "outrasenha");
        boolean inseriuDuplicado = gerenciador.inserir(duplicado);
        System.out.println("  • Tentativa de cadastrar 'ALICE@email.com': " +
                (inseriuDuplicado ? "Permitido (ERRO)" : "Negado com sucesso! E-mail já existente."));

        // 3. Listando usuários atuais
        System.out.println("\n[3] Listagem de todos os usuários cadastrados (" + gerenciador.getQuantidade() + "):");
        for (Usuario u : gerenciador.listar()) {
            System.out.println("  - " + u);
        }

        // 4. Removendo um usuário
        System.out.println("\n[4] Removendo usuário 'bob@email.com':");
        boolean removeuBob = gerenciador.remover("bob@email.com");
        System.out.println("  • Bob removido: " + removeuBob);

        // 5. Listagem após remoção
        System.out.println("\n[5] Listagem de usuários após a remoção de Bob (" + gerenciador.getQuantidade() + "):");
        gerenciador.listar().forEach(u -> System.out.println("  - " + u));


        // =========================================================================
        // QUESTÃO 5: Simulação de Navegador Web com Pilha (Stack / Deque)
        // =========================================================================
        System.out.println("\n====================================================================");
        System.out.println("QUESTÃO 05 - SIMULAÇÃO DE NAVEGADOR WEB (PILHA DE PÁGINAS HTML)");
        System.out.println("====================================================================");

        NavegadorWeb navegador = new NavegadorWeb();

        // 1. Navegando por páginas (empilhando)
        System.out.println("\n[1] Navegando pelas páginas da web:");
        navegador.visitar("Página Inicial - Google");
        navegador.visitar("Documentação - Java Collections Framework");
        navegador.visitar("Artigo - Entendendo a interface Deque no Java");
        navegador.visitar("Tutorial - Como usar Streams e Lambdas");

        // 2. Exibindo o estado atual da pilha
        System.out.println("\n[2] Estado atual do histórico de navegação:");
        navegador.exibirHistorico();

        // 3. Voltando páginas (desempilhando)
        System.out.println("\n[3] Simulando o botão 'Voltar' do navegador (desempilhando):");
        navegador.voltar(); // Volta para "Artigo - Entendendo a interface Deque no Java"
        navegador.voltar(); // Volta para "Documentação - Java Collections Framework"

        System.out.println("\n[4] Estado do histórico após voltar 2 vezes:");
        navegador.exibirHistorico();

        System.out.println("\n[5] Voltando até o início do histórico:");
        navegador.voltar(); // Volta para "Página Inicial - Google"
        navegador.voltar(); // Não há página anterior (fica em branco)


        // =========================================================================
        // QUESTÃO 6: Operações com Java Streams
        // =========================================================================
        System.out.println("\n====================================================================");
        System.out.println("QUESTÃO 06 - OPERAÇÕES COM JAVA STREAMS");
        System.out.println("====================================================================");

        // Sub-item 1: Remover todos os inteiros menores que 0
        System.out.println("\n--- [Item 1] Remover elementos menores que 0 (List<Integer>) ---");
        List<Integer> listaNumeros = List.of(-15, 20, -3, 0, 42, -8, 100, -1, 7, -99, 13);
        System.out.println("Lista original:  " + listaNumeros);
        List<Integer> apenasPositivos = ProcessadorStreams.removerNegativos(listaNumeros);
        System.out.println("Lista filtrada (>= 0): " + apenasPositivos);

        // Sub-item 2: Exibir todas as Strings que iniciam com a letra 'P'
        System.out.println("\n--- [Item 2] Exibir Strings que iniciam com a letra 'P' ---");
        List<String> listaPalavras = List.of(
                "Programação", "Java", "Python", "Polimorfismo",
                "Objeto", "Pilha", "Encapsulamento", "Paralelismo",
                "Herança", "Processamento"
        );
        System.out.println("Lista de entrada: " + listaPalavras);
        System.out.println("Palavras que iniciam com 'P':");
        ProcessadorStreams.exibirIniciadosComP(listaPalavras);

        // Sub-item 3: Adicionar palavras de um parágrafo em um Set e exibir as palavras únicas
        System.out.println("\n--- [Item 3] Palavras únicas de um parágrafo de texto em um Set ---");
        String paragrafoExemplo = "O Java Collections Framework e a API de Streams tornam o desenvolvimento em Java " +
                "muito mais produtivo. O uso de streams permite escrever código legível e declarativo, " +
                "enquanto as coleções do Java facilitam o gerenciamento de dados na memória.";

        System.out.println("Parágrafo analisado:\n\"" + paragrafoExemplo + "\"\n");
        Set<String> unicas = ProcessadorStreams.extrairEExibirPalavrasUnicas(paragrafoExemplo);

        System.out.println("\n====================================================================");
        System.out.println("TODAS AS QUESTÕES DA ATIVIDADE 06 FORAM EXECUTADAS COM SUCESSO!");
        System.out.println("====================================================================");
    }
}
