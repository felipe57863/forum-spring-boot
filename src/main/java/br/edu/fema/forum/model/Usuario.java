package br.edu.fema.forum.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Entidade que representa um usuário do fórum.
 */
@Entity
public class Usuario {

    /**
     * Identificador único do usuário.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nome do usuário.
     */
    private String nome;

    /**
     * E-mail do usuário.
     */
    private String email;

    /**
     * Senha do usuário.
     */
    private String senha;

    /**
     * Construtor padrão exigido pelo JPA/Hibernate.
     */
    public Usuario() {
    }

    /**
     * Construtor usado para cadastrar um novo usuário
     * a partir do UsuarioForm.
     */
    public Usuario(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    /**
     * Retorna o id do usuário.
     *
     * Será usado para montar a URI no ResponseEntity.
     */
    public Long getId() {
        return id;
    }

    /**
     * Retorna o nome do usuário.
     */
    public String getNome() {
        return nome;
    }

    /**
     * Retorna o e-mail do usuário.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Método hashCode usando o id como base.
     */
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;

        result = prime * result + ((id == null) ? 0 : id.hashCode());

        return result;
    }
}