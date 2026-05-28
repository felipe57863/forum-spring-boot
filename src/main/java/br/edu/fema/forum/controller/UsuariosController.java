package br.edu.fema.forum.controller;

import br.edu.fema.forum.controller.dto.UsuarioDto;
import br.edu.fema.forum.controller.form.UsuarioForm;
import br.edu.fema.forum.model.Usuario;
import br.edu.fema.forum.repository.UsuariosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * Controller responsável pelos endpoints relacionados a usuários.
 */
@RestController
@RequestMapping("/usuarios")
public class UsuariosController {

    /**
     * Repository de usuários.
     */
    @Autowired
    private UsuariosRepository usuariosRepository;

    /**
     * Lista todos os usuários cadastrados.
     *
     * Endpoint:
     * GET /usuarios
     */
    @GetMapping
    public List<UsuarioDto> lista() {
        List<Usuario> usuarios = usuariosRepository.findAll();

        return UsuarioDto.converter(usuarios);
    }

    /**
     * Cadastra um novo usuário.
     *
     * Endpoint:
     * POST /usuarios
     */
    @PostMapping
    @Transactional
    public ResponseEntity<UsuarioDto> cadastrar(
            @RequestBody UsuarioForm form,
            UriComponentsBuilder uriBuilder) {

        Usuario usuario = form.converter();

        usuariosRepository.save(usuario);

        URI uri = uriBuilder
                .path("/usuarios/{id}")
                .buildAndExpand(usuario.getId())
                .toUri();

        return ResponseEntity
                .created(uri)
                .body(new UsuarioDto(usuario));
    }
}