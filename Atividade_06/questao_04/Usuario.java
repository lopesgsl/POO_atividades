package questao_04;

import java.util.Objects;

/**
 * Representa um usuário do sistema.
 * Possui e-mail (chave única), nome e senha.
 */
public class Usuario {
    private String email;
    private String nome;
    private String senha;

    public Usuario(String email, String nome, String senha) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("O e-mail não pode ser nulo ou vazio.");
        }
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ser nulo ou vazio.");
        }
        if (senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("A senha não pode ser nula ou vazia.");
        }
        this.email = email.trim();
        this.nome = nome.trim();
        this.senha = senha;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("O e-mail não pode ser nulo ou vazio.");
        }
        this.email = email.trim();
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

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        if (senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("A senha não pode ser nula ou vazia.");
        }
        this.senha = senha;
    }

    /**
     * Dois usuários são considerados iguais se possuírem o mesmo e-mail
     * (comparação case-insensitive para evitar duplicações como user@email.com e USER@email.com).
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return email.equalsIgnoreCase(usuario.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email.toLowerCase());
    }

    @Override
    public String toString() {
        return String.format("Usuario{nome='%s', email='%s', senha='[PROTEGIDA]'}", nome, email);
    }
}
