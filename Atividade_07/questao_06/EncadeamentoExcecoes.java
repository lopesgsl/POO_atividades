package questao_06;

/**
 * Questão 6:
 * Demonstra o encadeamento de exceções (Exception Chaining):
 * captura uma exceção original de baixo nível, relança uma nova exceção
 * mantendo a original como causa e mostra como acessar essa causa com getCause().
 */
public class EncadeamentoExcecoes {

    /**
     * Camada de baixo nível: converte um texto para inteiro.
     * Lança NumberFormatException se o texto não representar um inteiro válido.
     */
    public static int converterParaInteiro(String texto) {
        return Integer.parseInt(texto);
    }

    /**
     * Camada intermediária: captura a exceção técnica original e relança
     * uma nova exceção de domínio mantendo a original como causa.
     *
     * @param entradaValor Texto recebido para configuração.
     * @return Valor inteiro convertido.
     * @throws FalhaProcessamentoException Exceção relançada contendo a causa original.
     */
    public static int processarConfiguracao(String entradaValor) throws FalhaProcessamentoException {
        try {
            return converterParaInteiro(entradaValor);
        } catch (NumberFormatException excecaoOriginal) {
            // Relança uma nova exceção passando a exceção original como 'causa'
            throw new FalhaProcessamentoException(
                    "Não foi possível processar o parâmetro numérico '" + entradaValor + "'.",
                    excecaoOriginal
            );
        }
    }

    /**
     * Executa o fluxo completo e demonstra como recuperar e inspecionar
     * a causa da exceção relançada usando {@link Throwable#getCause()}.
     */
    public static void executarDemonstracao() {
        String entradaInvalida = "42abc";
        System.out.println("Tentando processar a entrada: \"" + entradaInvalida + "\"");

        try {
            processarConfiguracao(entradaInvalida);
        } catch (FalhaProcessamentoException e) {
            System.out.println("\n[1] Exceção relançada capturada:");
            System.out.println("    • Classe:   " + e.getClass().getName());
            System.out.println("    • Mensagem: " + e.getMessage());

            // Acessando a exceção original por meio de getCause()
            Throwable causaOriginal = e.getCause();

            System.out.println("\n[2] Acessando a causa original via e.getCause():");
            if (causaOriginal != null) {
                System.out.println("    • Classe da causa:   " + causaOriginal.getClass().getName());
                System.out.println("    • Mensagem da causa: " + causaOriginal.getMessage());
            } else {
                System.out.println("    • Nenhuma causa associada.");
            }

            System.out.println("\n[3] Stack trace completo evidenciando o encadeamento ('Caused by'):");
            e.printStackTrace(System.out);
        }
    }

    public static void main(String[] args) {
        executarDemonstracao();
    }
}
