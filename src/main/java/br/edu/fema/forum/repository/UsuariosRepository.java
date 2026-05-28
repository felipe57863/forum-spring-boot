package br.edu.fema.forum.repository;

import br.edu.fema.forum.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository responsável pelo acesso aos dados da entidade Usuario.
 *
 * Esta interface permite buscar, salvar, alterar e remover usuários
 * usando os métodos prontos do JpaRepository.
 */
public interface UsuariosRepository extends JpaRepository<Usuario, Long> {

}