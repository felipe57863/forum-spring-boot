package br.edu.fema.forum.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Entidade que representa um curso dentro do fórum.
 */
@Entity
public class Curso {

    /**
     * Identificador único do curso.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nome do curso.
     */
    private String nome;

    /**
     * Categoria do curso.
     */
    private String categoria;

    /**
     * Construtor padrão exigido pelo JPA/Hibernate.
     */
    public Curso() {
    }

    /**
     * Construtor usado para criar um novo curso.
     */
    public Curso(String nome, String categoria) {
        this.nome = nome;
        this.categoria = categoria;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    /**
     * Altera apenas o nome do curso.
     *
     * A categoria não recebe setter nesta etapa porque a regra
     * da apostila diz que somente o nome pode ser alterado.
     */
    public void setNome(String nome) {
        this.nome = nome;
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