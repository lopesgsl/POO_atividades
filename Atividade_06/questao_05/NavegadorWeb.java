package questao_05;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.Optional;

/**
 * Simulação de um navegador web utilizando uma Pilha (Stack) de Strings
 * para armazenar o histórico de navegação com os títulos das páginas HTML.
 *
 * Em Java moderno, a interface Deque implementada por ArrayDeque é a estrutura
 * oficialmente recomendada pela documentação da Oracle para operações LIFO (Last-In, First-Out),
 * sendo mais eficiente e moderna que a classe legada java.util.Stack.
 */
public class NavegadorWeb {

    // Pilha contendo os títulos das páginas visitadas
    private final Deque<String> pilhaHistorico;

    public NavegadorWeb() {
        this.pilhaHistorico = new ArrayDeque<>();
    }

    /**
     * Navega para uma nova página, adicionando o título ao topo da pilha.
     * @param tituloPagina Título da página HTML visitada.
     */
    public void visitar(String tituloPagina) {
        if (tituloPagina == null || tituloPagina.isBlank()) {
            throw new IllegalArgumentException("O título da página não pode ser nulo ou vazio.");
        }
        pilhaHistorico.push(tituloPagina.trim());
        System.out.printf("[Navegador] Visitando: \"%s\" (adicionada ao topo da pilha)%n", tituloPagina.trim());
    }

    /**
     * Retorna à página anterior desempilhando a página atual.
     * @return Optional com o título da página anterior acessada, ou vazio caso não haja página para voltar.
     */
    public Optional<String> voltar() {
        if (pilhaHistorico.isEmpty()) {
            System.out.println("[Navegador] O histórico está vazio. Nenhuma página carregada.");
            return Optional.empty();
        }

        if (pilhaHistorico.size() == 1) {
            String paginaFechada = pilhaHistorico.pop();
            System.out.printf("[Navegador] Desempilhando \"%s\". Não há página anterior no histórico (navegador em branco).%n", paginaFechada);
            return Optional.empty();
        }

        String paginaSaindo = pilhaHistorico.pop();
        String paginaAtual = pilhaHistorico.peek();
        System.out.printf("[Navegador] Voltando de \"%s\" -> Página atual: \"%s\"%n", paginaSaindo, paginaAtual);
        return Optional.ofNullable(paginaAtual);
    }

    /**
     * Retorna a página atualmente aberta (topo da pilha) sem desempilhar.
     */
    public Optional<String> getPaginaAtual() {
        return Optional.ofNullable(pilhaHistorico.peek());
    }

    /**
     * Exibe o histórico de navegação atual (do topo da pilha para a base).
     */
    public void exibirHistorico() {
        System.out.println("--- Histórico da Pilha (Topo -> Base) ---");
        if (pilhaHistorico.isEmpty()) {
            System.out.println("  (Histórico vazio)");
            return;
        }

        int nivel = 1;
        for (String titulo : pilhaHistorico) {
            if (nivel == 1) {
                System.out.printf("  [%d] %s  <-- PÁGINA ATUAL (Topo)%n", nivel, titulo);
            } else {
                System.out.printf("  [%d] %s%n", nivel, titulo);
            }
            nivel++;
        }
        System.out.println("-----------------------------------------");
    }

    /**
     * Retorna a quantidade de páginas atualmente no histórico da pilha.
     */
    public int getTamanhoHistorico() {
        return pilhaHistorico.size();
    }
}
