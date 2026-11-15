package questao_06;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Executa as operações solicitadas na Questão 6 utilizando a API de Streams do Java:
 * 1. Filtragem de números menores que 0 em uma lista de inteiros.
 * 2. Filtragem e exibição de Strings iniciadas com a letra 'P'.
 * 3. Tokenização de parágrafo de texto, inserção em conjunto (Set) e exibição de palavras únicas.
 */
public class ProcessadorStreams {

    /**
     * Item 1: Dada uma lista de inteiros, remove todos os elementos menores que 0.
     * Na abordagem funcional de Streams, isso é feito filtrando os elementos que atendem à condição (n >= 0).
     *
     * @param inteiros Lista original de inteiros.
     * @return Nova lista contendo apenas os números maiores ou iguais a 0.
     */
    public static List<Integer> removerNegativos(List<Integer> inteiros) {
        if (inteiros == null) {
            return Collections.emptyList();
        }
        return inteiros.stream()
                .filter(n -> n >= 0)
                .collect(Collectors.toList());
    }

    /**
     * Item 2: Dada uma lista de Strings, exibe todos os elementos que iniciam com a letra 'P'.
     *
     * @param strings Lista de Strings de entrada.
     * @return Lista filtrada com os elementos que iniciam com 'P'/'p'.
     */
    public static List<String> exibirIniciadosComP(List<String> strings) {
        if (strings == null) {
            return Collections.emptyList();
        }

        List<String> resultado = strings.stream()
                .filter(Objects::nonNull)
                .filter(s -> s.trim().toUpperCase().startsWith("P"))
                .collect(Collectors.toList());

        resultado.forEach(s -> System.out.println("  -> " + s));
        return resultado;
    }

    /**
     * Item 3: Dado um parágrafo de texto, adiciona todas as palavras em um conjunto (Set)
     * e exibe as palavras únicas.
     *
     * @param paragrafo Texto de entrada.
     * @return Conjunto (Set) contendo as palavras únicas encontradas.
     */
    public static Set<String> extrairEExibirPalavrasUnicas(String paragrafo) {
        if (paragrafo == null || paragrafo.isBlank()) {
            System.out.println("  (Parágrafo vazio)");
            return Collections.emptySet();
        }

        // Divide o texto removendo pontuações e espaços em branco (\p{L} cobre caracteres acentuados)
        Set<String> palavrasUnicas = Arrays.stream(paragrafo.split("[^\\p{L}\\p{Nd}]+"))
                .map(String::trim)
                .filter(p -> !p.isBlank())
                .map(String::toLowerCase) // Normaliza para minúsculas para não duplicar 'Java' e 'java'
                .collect(Collectors.toCollection(TreeSet::new)); // TreeSet mantém as palavras ordenadas alfabeticamente

        System.out.println("Palavras únicas encontradas (" + palavrasUnicas.size() + " no total):");
        palavrasUnicas.forEach(p -> System.out.println("  • " + p));

        return palavrasUnicas;
    }
}
