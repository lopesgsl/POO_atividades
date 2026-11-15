package questao_04;

import java.util.*;

/**
 * Gerencia a inserção, listagem e remoção de usuários garantindo a unicidade do e-mail.
 *
 * Escolha da Coleção:
 * Foi utilizado um Map<String, Usuario> (especificamente LinkedHashMap<String, Usuario>),
 * utilizando a versão normalizada do e-mail (lowercase) como chave e o objeto Usuario como valor.
 *
 * Motivos para a escolha do Map:
 * 1. Unicidade garantida por chave: As chaves de um Map são únicas por definição, impossibilitando
 *    e-mails duplicados.
 * 2. Complexidade O(1) para operações chave: Inserção, busca e remoção por e-mail acontecem em tempo O(1)
 *    médio (amortizado), sem a necessidade de varrer toda a coleção (diferente de uma List que seria O(n)).
 * 3. Conveniência em relação ao Set: Em um Set<Usuario>, para remover ou buscar um usuário sabendo apenas
 *    seu e-mail, seria necessário instanciar um objeto fictício "dummy" de Usuario ou percorrer o conjunto.
 *    No Map, a busca e remoção direta pela chave 'email' é nativa, limpa e eficiente.
 * 4. LinkedHashMap preserva a ordem de inserção dos usuários ao listá-los.
 */
public class GerenciadorUsuarios {

    private final Map<String, Usuario> usuariosPorEmail;

    public GerenciadorUsuarios() {
        this.usuariosPorEmail = new LinkedHashMap<>();
    }

    /**
     * Insere um novo usuário no sistema.
     * @param usuario Objeto Usuario a ser inserido.
     * @return true se o usuário foi inserido com sucesso; false se o e-mail já estiver cadastrado.
     */
    public boolean inserir(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("O usuário não pode ser nulo.");
        }
        String chaveEmail = normalizarEmail(usuario.getEmail());

        if (usuariosPorEmail.containsKey(chaveEmail)) {
            return false; // E-mail já existente, inserção negada
        }

        usuariosPorEmail.put(chaveEmail, usuario);
        return true;
    }

    /**
     * Remove um usuário a partir do seu e-mail.
     * @param email E-mail do usuário a ser removido.
     * @return true se o usuário foi encontrado e removido; false caso contrário.
     */
    public boolean remover(String email) {
        if (email == null || email.isBlank()) {
            return false;
        }
        String chaveEmail = normalizarEmail(email);
        return usuariosPorEmail.remove(chaveEmail) != null;
    }

    /**
     * Retorna a lista contendo todos os usuários cadastrados.
     * A lista retornada é imutável para proteger o encapsulamento.
     */
    public List<Usuario> listar() {
        return Collections.unmodifiableList(new ArrayList<>(usuariosPorEmail.values()));
    }

    /**
     * Busca um usuário pelo seu e-mail.
     * @param email E-mail a ser pesquisado.
     * @return Optional contendo o usuário se encontrado, ou vazio se não existir.
     */
    public Optional<Usuario> buscarPorEmail(String email) {
        if (email == null || email.isBlank()) {
            return Optional.empty();
        }
        return Optional.ofNullable(usuariosPorEmail.get(normalizarEmail(email)));
    }

    /**
     * Retorna a quantidade total de usuários cadastrados.
     */
    public int getQuantidade() {
        return usuariosPorEmail.size();
    }

    /**
     * Normaliza o e-mail (remove espaços nas extremidades e converte para minúsculas)
     * para garantir consistência na chave de busca.
     */
    private String normalizarEmail(String email) {
        return email.trim().toLowerCase();
    }
}
