package questao_05;

/**
 * Exceção verificada (checked exception) lançada quando uma idade informada
 * está fora do intervalo permitido (menor que 0 ou maior que 150).
 */
public class IdadeInvalidaException extends Exception {

    private final Integer idadeInformada;

    public IdadeInvalidaException(String mensagem) {
        super(mensagem);
        this.idadeInformada = null;
    }

    public IdadeInvalidaException(int idadeInformada) {
        super(String.format("Idade inválida: %d. A idade deve estar entre 0 e 150 anos.", idadeInformada));
        this.idadeInformada = idadeInformada;
    }

    public IdadeInvalidaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
        this.idadeInformada = null;
    }

    public Integer getIdadeInformada() {
        return idadeInformada;
    }
}
