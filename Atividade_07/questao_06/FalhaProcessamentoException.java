package questao_06;

/**
 * Exceção de alto nível usada para encapsular uma exceção original de baixo nível,
 * preservando-a como causa (Exception Chaining).
 */
public class FalhaProcessamentoException extends Exception {

    public FalhaProcessamentoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
