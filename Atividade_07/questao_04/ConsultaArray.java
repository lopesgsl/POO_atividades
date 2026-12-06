package questao_04;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Questão 4:
 * Lê 5 números inteiros e os armazena em um array.
 * Permite que o usuário acesse um índice do array, tratando o caso em que
 * um índice inválido é informado (ArrayIndexOutOfBoundsException), além de
 * tratar entradas não numéricas (NumberFormatException).
 */
public class ConsultaArray {

    public static final int QUANTIDADE_NUMEROS = 5;

    private final int[] numeros;

    public ConsultaArray() {
        this.numeros = new int[QUANTIDADE_NUMEROS];
    }

    /**
     * Armazena um número na posição especificada do array.
     *
     * @param indice Índice do array (0 a 4).
     * @param valor  Valor inteiro a ser armazenado.
     */
    public void definirNumero(int indice, int valor) {
        numeros[indice] = valor;
    }

    /**
     * Acessa diretamente o array no índice informado.
     * Caso o índice esteja fora dos limites [0, 4], a JVM lança
     * ArrayIndexOutOfBoundsException naturalmente para que seja tratada pelo chamador.
     *
     * @param indice Índice solicitado pelo usuário.
     * @return O número armazenado na posição informada.
     */
    public int acessarIndice(int indice) {
        return numeros[indice];
    }

    /**
     * Retorna uma cópia defensiva do array armazenado.
     */
    public int[] getNumeros() {
        return numeros.clone();
    }

    /**
     * Executa o fluxo interativo de leitura dos 5 números e consulta por índice.
     *
     * @param scanner Scanner compartilhado para leitura da entrada padrão.
     */
    public static void executar(Scanner scanner) {
        ConsultaArray consulta = new ConsultaArray();

        System.out.println("Digite " + QUANTIDADE_NUMEROS + " números inteiros para preencher o array:");
        for (int i = 0; i < QUANTIDADE_NUMEROS; i++) {
            while (true) {
                System.out.printf("  Número [%d de %d]: ", i + 1, QUANTIDADE_NUMEROS);
                if (!scanner.hasNextLine()) {
                    System.out.println("\n[Aviso] Fim da entrada detectado antes de concluir a leitura.");
                    return;
                }
                String entrada = scanner.nextLine().trim();
                try {
                    int valor = Integer.parseInt(entrada);
                    consulta.definirNumero(i, valor);
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("  [Erro] Entrada inválida ('" + entrada + "'). Digite um número inteiro.");
                }
            }
        }

        System.out.println("\nArray armazenado: " + Arrays.toString(consulta.getNumeros()));
        System.out.println("Índices válidos: 0 até " + (QUANTIDADE_NUMEROS - 1));

        while (true) {
            System.out.print("\nDigite o índice que deseja acessar (0 a " + (QUANTIDADE_NUMEROS - 1)
                    + ") ou 'sair' para encerrar: ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String entrada = scanner.nextLine().trim();
            if (entrada.equalsIgnoreCase("sair")) {
                System.out.println("Consulta ao array encerrada.");
                break;
            }

            try {
                int indice = Integer.parseInt(entrada);
                int valor = consulta.acessarIndice(indice);
                System.out.printf("  -> Valor encontrado no índice %d: %d%n", indice, valor);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.printf("  [Erro] Índice inválido (%s)! Informe um índice entre 0 e %d. (Detalhe: %s)%n",
                        entrada, QUANTIDADE_NUMEROS - 1, e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("  [Erro] Entrada inválida ('" + entrada
                        + "'). Informe um número inteiro para o índice ou 'sair'.");
            }
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            executar(scanner);
        }
    }
}
