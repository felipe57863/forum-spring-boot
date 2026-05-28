package br.edu.fema.forum.repository;

import br.edu.fema.forum.model.StatusTopico;
import br.edu.fema.forum.model.Topico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repository responsável pelo acesso aos dados da entidade Topico.
 *
 * Ao estender JpaRepository, esta interface já possui métodos prontos,
 * como findAll(), findById(), save() e delete().
 */
public interface TopicosRepository extends JpaRepository<Topico, Long> {

    /**
     * Busca tópicos pelo nome do curso.
     *
     * O Spring Data JPA entende o nome do método:
     * findByCursoNome
     *
     * Isso significa:
     * buscar Topico pelo atributo curso.nome.
     */
    List<Topico> findByCursoNome(String nomeCurso);

    /**
     * Busca tópicos pelo status.
     *
     * Exemplo:
     * NAO_RESPONDIDO
     * NAO_SOLUCIONADO
     * SOLUCIONADO
     * FECHADO
     */
    List<Topico> findByStatus(StatusTopico status);
}