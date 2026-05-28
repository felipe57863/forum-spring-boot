package br.edu.fema.forum.controller.form;

import br.edu.fema.forum.model.Curso;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

/**
 * Form usado para receber os dados de cadastro de um novo curso.
 *
 * A atividade da apostila pede validação para:
 * - não aceitar nome em branco;
 * - não aceitar categoria em branco;
 * - exigir no mínimo 5 caracteres.
 */
public class CursoForm {

    /**
     * Nome do curso.
     */
    @NotNull
    @NotEmpty
    @Length(min = 5)
    private String nome;

    /**
     * Categoria do curso.
     */
    @NotNull
    @NotEmpty
    @Length(min = 5)
    private String categoria;

    /**
     * Construtor padrão necessário para o Spring/Jackson.
     */
    public CursoForm() {
    }

    /**
     * Converte o Form em uma entidade Curso.
     */
    public Curso converter() {
        return new Curso(this.nome, this.categoria);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}