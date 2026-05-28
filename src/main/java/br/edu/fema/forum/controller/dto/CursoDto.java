package br.edu.fema.forum.controller.dto;

import br.edu.fema.forum.model.Curso;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.stream.Collectors;

/**
 * DTO usado para devolver dados de cursos pela API.
 *
 * DTO representa os dados que saem da API para o cliente.
 */
public class CursoDto {

    /**
     * Id do curso.
     */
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
     * Construtor que recebe uma entidade Curso
     * e copia os dados que serão devolvidos no JSON.
     */
    public CursoDto(Curso curso) {
        this.id = curso.getId();
        this.nome = curso.getNome();
        this.categoria = curso.getCategoria();
    }

    /**
     * Retorna o id do curso.
     */
    public Long getId() {
        return id;
    }

    /**
     * Retorna o nome do curso.
     */
    public String getNome() {
        return nome;
    }

    /**
     * Retorna a categoria do curso.
     */
    public String getCategoria() {
        return categoria;
    }

    /**
     * Converte uma lista de Curso para uma lista de CursoDto.
     *
     * Mantido para não quebrar outras partes do projeto
     * que possam usar lista simples.
     */
    public static List<CursoDto> converter(List<Curso> cursos) {
        return cursos.stream()
                .map(CursoDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Converte uma página de Curso para uma página de CursoDto.
     *
     * Esse método será usado na paginação do endpoint:
     * GET /cursos?pagina=0&qtd=2
     */
    public static Page<CursoDto> converter(Page<Curso> cursos) {
        return cursos.map(CursoDto::new);
    }
}