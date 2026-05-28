package br.edu.fema.forum.repository;

import br.edu.fema.forum.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository responsável pelo acesso aos dados da entidade Curso.
 *
 * Será usado no cadastro de tópico para localizar o curso
 * pelo nome informado no JSON.
 */
public interface CursoRepository extends JpaRepository<Curso, Long> {

    /**
     * Busca um curso pelo nome.
     *
     * Exemplo:
     * findByNome("Spring Boot")
     */
    Curso findByNome(String nomeCurso);
}