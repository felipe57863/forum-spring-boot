package br.edu.fema.forum.repository;

import br.edu.fema.forum.model.Resposta;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository responsável pelo acesso aos dados da entidade Resposta.
 */
public interface RespostasRepository extends JpaRepository<Resposta, Long> {

}