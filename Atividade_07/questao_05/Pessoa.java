package questao_05;

/**
 * Questão 5:
 * Classe que recebe a idade de uma pessoa e lança {@link IdadeInvalidaException}
 * caso a idade seja menor que 0 ou maior que 150.
 */
public class Pessoa {

    public static final int IDADE_MINIMA = 0;
    public static final int IDADE_MAXIMA = 150;

    private String nome;
    private int idade;

    public Pessoa(int idade) throws IdadeInvalidaException {
        this("Sem nome", idade);
    }

    public Pessoa(String nome, int idade) throws IdadeInvalidaException {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ser nulo ou vazio.");
        }
        this.nome = nome.trim();
        setIdade(idade);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ser nulo ou vazio.");
        }
        this.nome = nome.trim();
    }

    public int getIdade() {
        return idade;
    }

    /**
     * Define a idade da pessoa após validar o intervalo permitido [0, 150].
     *
     * @param idade Idade a ser atribuída.
     * @throws IdadeInvalidaException Se a idade for menor que 0 ou maior que 150.
     */
    public void setIdade(int idade) throws IdadeInvalidaException {
        if (idade < IDADE_MINIMA || idade > IDADE_MAXIMA) {
            throw new IdadeInvalidaException(idade);
        }
        this.idade = idade;
    }

    @Override
    public String toString() {
        return String.format("Pessoa{nome='%s', idade=%d}", nome, idade);
    }

    /**
     * Executa cenários de teste demonstrando idades válidas e o lançamento
     * da exceção IdadeInvalidaException para idades inválidas.
     */
    public static void executarDemonstracao() {
        String[] nomes = {"Ana", "Recém-nascido", "Centenário", "Carlos", "Matusalém"};
        int[] idadesTeste = {25, 0, 150, -5, 151};

        for (int i = 0; i < idadesTeste.length; i++) {
            String nomeTeste = nomes[i];
            int idadeTeste = idadesTeste[i];
            try {
                Pessoa pessoa = new Pessoa(nomeTeste, idadeTeste);
                System.out.println("  [OK] Pessoa criada com sucesso -> " + pessoa);
            } catch (IdadeInvalidaException e) {
                System.out.printf("  [Exceção capturada] Ao criar '%s' com idade %d -> %s%n",
                        nomeTeste, idadeTeste, e.getMessage());
            }
        }

        System.out.println("\nTestando alteração de idade via setIdade():");
        try {
            Pessoa joao = new Pessoa("João", 30);
            System.out.println("  [OK] Inicial: " + joao);
            joao.setIdade(200);
        } catch (IdadeInvalidaException e) {
            System.out.println("  [Exceção capturada] setIdade(200) -> " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        executarDemonstracao();
    }
}
