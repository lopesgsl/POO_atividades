import questao_04.ConsultaArray;
import questao_05.Pessoa;
import questao_06.EncadeamentoExcecoes;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // O uso de try-with-resources garante o fechamento automático do Scanner ao final do bloco
        try (Scanner scanner = new Scanner(System.in)) {
            // =========================================================================
            // QUESTÃO 4: Leitura de 5 números em array e tratamento de índice inválido
            // =========================================================================
            System.out.println("====================================================================");
            System.out.println("QUESTÃO 04 - ARRAY DE 5 NÚMEROS E TRATAMENTO DE ÍNDICE INVÁLIDO");
            System.out.println("====================================================================");
            ConsultaArray.executar(scanner);

            // =========================================================================
            // QUESTÃO 5: Exceção customizada IdadeInvalidaException (0 <= idade <= 150)
            // =========================================================================
            System.out.println("\n====================================================================");
            System.out.println("QUESTÃO 05 - EXCEÇÃO CUSTOMIZADA (IdadeInvalidaException)");
            System.out.println("====================================================================");
            Pessoa.executarDemonstracao();

            // =========================================================================
            // QUESTÃO 6: Captura, relançamento com causa e acesso via getCause()
            // =========================================================================
            System.out.println("\n====================================================================");
            System.out.println("QUESTÃO 06 - ENCADEAMENTO DE EXCEÇÕES (RELANÇAMENTO E getCause())");
            System.out.println("====================================================================");
            EncadeamentoExcecoes.executarDemonstracao();

            System.out.println("\n====================================================================");
            System.out.println("TODAS AS QUESTÕES DA ATIVIDADE 07 FORAM EXECUTADAS COM SUCESSO!");
            System.out.println("====================================================================");
        }
    }
}
